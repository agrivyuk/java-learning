/** Нагрузка для наблюдения за памятью. */
public class MemoryDemo {
  /** Выделяет и удерживает память. */
  public static void main(String[] args) throws InterruptedException {
    byte[][] data = new byte[16][];
    for (int i = 0; i < data.length; i++) {
      data[i] = new byte[1024 * 1024];
    }
    System.out.println("Loaded " + data.length + " MB");
    Thread.sleep(60000);
    System.out.println(data[0].length);
  }
}
