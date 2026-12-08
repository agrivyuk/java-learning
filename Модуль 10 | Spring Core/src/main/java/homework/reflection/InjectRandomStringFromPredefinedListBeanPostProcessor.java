package homework.reflection;

import java.util.concurrent.ThreadLocalRandom;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.util.ReflectionUtils;

class InjectRandomStringFromPredefinedListBeanPostProcessor implements BeanPostProcessor {
  // заполняем поля до инициализации
  public Object postProcessBeforeInitialization(Object bean, String name) throws BeansException {
    ReflectionUtils.doWithFields(
        bean.getClass(),
        field -> {
          InjectRandomString annotation = field.getAnnotation(InjectRandomString.class);
          if (annotation == null) {
            return;
          }
          String[] options = annotation.value();
          if (field.getType() != String.class || options.length == 0) {
            throw new IllegalStateException("Некорректная аннотация на " + field.getName());
          }
          ReflectionUtils.makeAccessible(field);
          ReflectionUtils.setField(
              field, bean, options[ThreadLocalRandom.current().nextInt(options.length)]);
        });
    return bean;
  }
}
