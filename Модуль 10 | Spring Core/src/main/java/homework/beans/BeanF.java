package homework.beans;

class BeanF {
  BeanF() {
    System.out.println("BeanF: конструктор");
  }

  public void init() {
    System.out.println("BeanF: init");
  }

  public void destroy() {
    System.out.println("BeanF: destroy");
  }
}
