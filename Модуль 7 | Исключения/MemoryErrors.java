import java.io.BufferedWriter;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.tools.ToolProvider;

/** Примеры ошибок памяти JVM. */
public class MemoryErrors {
  private static volatile Block head;
  private static volatile Object keep;

  private static class Block {
    final Block previous;
    long word1;
    long word2;
    long word3;
    long word4;
    long word5;
    long word6;
    long word7;
    long word8;

    Block(Block previous) {
      this.previous = previous;
      word1 = word2 = word3 = word4 = word5 = word6 = word7 = word8 = 1;
    }
  }

  private static void heapList() {
    List<byte[]> blocks = new ArrayList<>();
    keep = blocks;
    while (true) {
      blocks.add(new byte[64 * 1024]);
    }
  }

  // удерживаем цепочку объектов
  private static void heapBlocks() {
    try {
      while (true) {
        head = new Block(head);
      }
    } catch (OutOfMemoryError error) {
      head = null;
      throw error;
    }
  }

  // загружаем классы разными загрузчиками
  private static void metaspace() {
    List<Class<?>> classes = new ArrayList<>();
    keep = classes;
    while (true) {
      ClassLoader loader = new ClassLoader(MemoryErrors.class.getClassLoader()) {};
      classes.add(Proxy.getProxyClass(loader, Runnable.class));
    }
  }

  private static int recurse(int depth) {
    return 1 + recurse(depth + 1);
  }

  // вызываем цепочку разных методов
  private static void stackChain() throws Exception {
    Path dir = Files.createTempDirectory("stack-chain");
    Path source = dir.resolve("Chain.java");
    try (BufferedWriter writer = Files.newBufferedWriter(source)) {
      writer.write("public class Chain implements Runnable { public void run() { step0(0); }\n");
      for (int i = 0; i < 16000; i++) {
        writer.write(
            "static long step" + i + "(long n) { return n + step" + (i + 1) + "(n + 1); }\n");
      }
      writer.write("static long step16000(long n) { return n; } }\n");
    }
    if (ToolProvider.getSystemJavaCompiler().run(null, null, null, source.toString()) != 0) {
      throw new IllegalStateException("Не удалось собрать цепочку");
    }
    try (URLClassLoader loader = new URLClassLoader(new URL[] {dir.toUri().toURL()})) {
      Runnable chain = (Runnable) loader.loadClass("Chain").getDeclaredConstructor().newInstance();
      chain.run();
    } finally {
      Files.deleteIfExists(dir.resolve("Chain.class"));
      Files.deleteIfExists(source);
      Files.deleteIfExists(dir);
    }
  }

  /** Запускает выбранный пример ошибки. */
  public static void main(String[] args) throws Exception {
    switch (args[0]) {
      case "heap-list":
        heapList();
        break;
      case "heap-blocks":
        heapBlocks();
        break;
      case "metaspace":
        metaspace();
        break;
      case "stack-recursive":
        System.out.println(recurse(0));
        break;
      case "stack-chain":
        stackChain();
        break;
      default:
        throw new IllegalArgumentException(args[0]);
    }
  }
}
