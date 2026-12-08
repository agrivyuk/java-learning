package homework.beans;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/** Пример настройки бинов через XML. */
public class BeansDemo {
  /** Запускает примеры работы бинов. */
  public static void main(String[] args) {
    try (ClassPathXmlApplicationContext context =
        new ClassPathXmlApplicationContext("beans/beans.xml")) {
      BeanB b = context.getBean(BeanB.class);
      System.out.println(b.beanA.message);

      BeanC c = context.getBean(BeanC.class);
      BeanD first = c.fresh();
      System.out.println("BeanC singleton: " + (c == context.getBean(BeanC.class)));
      System.out.println("Постоянное поле BeanC: " + (c.saved == c.saved()));
      System.out.println("Новые prototype: " + (c.saved != first && first != c.fresh()));

      System.out.println(context.getBean(BeanE.class).message());
    }
  }
}
