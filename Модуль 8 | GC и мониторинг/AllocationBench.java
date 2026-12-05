import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.LockSupport;

/** Нагрузка для сравнения сборщиков. */
public class AllocationBench {
  private static volatile byte[][] lastBatch;

  /** Запускает и измеряет нагрузку. */
  public static void main(String[] args) throws InterruptedException {
    int workers = Integer.parseInt(args[0]);
    int seconds = Integer.parseInt(args[1]);
    long target = Long.parseLong(args[2]);
    Thread[] threads = new Thread[workers];
    long[] totals = new long[workers];
    CountDownLatch start = new CountDownLatch(1);
    long[] time = new long[1];

    for (int i = 0; i < workers; i++) {
      final int index = i;
      threads[i] =
          new Thread(
              () -> {
                try {
                  start.await();
                  totals[index] = work(time[0], seconds, target / workers);
                } catch (InterruptedException stopped) {
                  Thread.currentThread().interrupt();
                }
              });
      threads[i].start();
    }
    time[0] = System.nanoTime();
    start.countDown();
    for (Thread thread : threads) {
      thread.join();
    }

    long sum = 0;
    for (long count : totals) {
      sum += count;
    }
    System.out.println("ops=" + sum + " seconds=" + (System.nanoTime() - time[0]) / 1e9);
  }

  // выделяем блоки в цикле
  private static long work(long start, int seconds, long target) {
    byte[][] recent = new byte[256][];
    long count = 0;
    long end = start + seconds * 1_000_000_000L;
    while (System.nanoTime() < end) {
      for (int i = 0; i < 32; i++) {
        byte[] block = new byte[8192];
        block[0] = (byte) count;
        recent[(int) (count++ % recent.length)] = block;
      }
      if (target > 0) {
        long delay = start + count * 1_000_000_000L / target - System.nanoTime();
        if (delay > 0) {
          LockSupport.parkNanos(delay);
        }
      }
    }
    lastBatch = recent;
    return count;
  }
}
