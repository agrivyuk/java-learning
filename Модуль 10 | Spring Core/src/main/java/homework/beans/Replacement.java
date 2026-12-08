package homework.beans;

import org.springframework.beans.factory.support.MethodReplacer;

class Replacement implements MethodReplacer {
  public Object reimplement(Object bean, java.lang.reflect.Method method, Object[] args) {
    return "Метод заменен через XML";
  }
}
