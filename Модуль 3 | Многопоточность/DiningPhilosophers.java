import java.util.concurrent.ThreadLocalRandom;

/** Пример с обедающими философами. */
public class DiningPhilosophers {
  /** Запускает потоки философов. */
  public static void main(String[] args) throws InterruptedException {
    int rounds = args.length == 0 ? 0 : Integer.parseInt(args[0]);
    Object[] forks = new Object[5];
    for (int i = 0; i < forks.length; i++) {
      forks[i] = new Object();
    }

    Thread[] threads = new Thread[forks.length];
    for (int i = 0; i < threads.length; i++) {
      int id = i;
      int right = (i + 1) % forks.length;
      Object first = forks[Math.min(i, right)];
      Object second = forks[Math.max(i, right)];
      threads[i] = new Thread(() -> dine(id + 1, first, second, rounds));
      threads[i].start();
    }
    for (Thread thread : threads) {
      thread.join();
    }
  }

  // думаем и берем вилки
  private static void dine(int id, Object first, Object second, int rounds) {
    try {
      for (int round = 0; rounds == 0 || round < rounds; round++) {
        System.out.println("Philosopher " + id + " thinking");
        pause();
        synchronized (first) {
          synchronized (second) {
            System.out.println("Philosopher " + id + " eating");
            pause();
          }
        }
      }
    } catch (InterruptedException stopped) {
      Thread.currentThread().interrupt();
    }
  }

  private static void pause() throws InterruptedException {
    Thread.sleep(ThreadLocalRandom.current().nextInt(10, 40));
  }
}
