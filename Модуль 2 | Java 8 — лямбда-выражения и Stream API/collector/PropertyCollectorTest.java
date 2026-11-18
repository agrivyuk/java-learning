package collector;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Проверки коллектора свойств. */
public class PropertyCollectorTest {
  /** Запускает проверки коллектора. */
  public static void main(String[] args) {
    List<SomeEntity> entities = PropertyCollector.examples();
    check(entities, Property.PROP1, 1, 3);
    check(entities, Property.PROP2, 2, 2);
    check(entities, Property.PROP3, 2, 2);
    check(entities, Property.PROP4, 1, 1);
    check(entities, Property.PROP5, 1, 1);
    check(Collections.emptyList(), Property.PROP1, 0, 0);
    System.out.println("Все проверки прошли");
  }

  private static void check(
      List<SomeEntity> entities, Property property, int falseCount, int trueCount) {
    Map<Boolean, Integer> expected = new HashMap<>();
    expected.put(false, falseCount);
    expected.put(true, trueCount);
    PropertyCollector collector = new PropertyCollector(property);
    if (!expected.equals(entities.stream().collect(collector))
        || !expected.equals(entities.parallelStream().collect(collector))) {
      throw new AssertionError(property + ": ожидалось " + expected);
    }
  }
}
