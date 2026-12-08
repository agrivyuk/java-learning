package homework.reflection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/** Пример подстановки случайной строки. */
public class ReflectionDemo {
  /** Запускает пример с постпроцессором. */
  public static void main(String[] args) {
    try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
      context.registerBean(InjectRandomStringFromPredefinedListBeanPostProcessor.class);
      context.registerBean(Greeting.class);
      context.refresh();
      System.out.println("Случайная строка: " + context.getBean(Greeting.class).value);
    }
  }

  static class Greeting {
    @InjectRandomString({"Привет", "Добрый день", "Здравствуйте"})
    String value;
  }
}
