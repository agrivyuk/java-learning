package collector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/** Подсчет значений свойства. */
public class PropertyCollector implements Collector<SomeEntity, int[], HashMap<Boolean, Integer>> {
  private final Property property;

  PropertyCollector(Property property) {
    this.property = property;
  }

  public Supplier<int[]> supplier() {
    return () -> new int[2];
  }

  // учитываем значение свойства
  @Override
  public BiConsumer<int[], SomeEntity> accumulator() {
    return (counts, entity) -> {
      Boolean value = entity.properties.get(property);
      if (value != null) {
        counts[value ? 1 : 0]++;
      }
    };
  }

  // складываем частичные результаты
  @Override
  public BinaryOperator<int[]> combiner() {
    return (left, right) -> {
      left[0] += right[0];
      left[1] += right[1];
      return left;
    };
  }

  // собираем итоговую карту
  @Override
  public Function<int[], HashMap<Boolean, Integer>> finisher() {
    return counts -> {
      HashMap<Boolean, Integer> result = new HashMap<>();
      result.put(false, counts[0]);
      result.put(true, counts[1]);
      return result;
    };
  }

  public Set<Characteristics> characteristics() {
    return Collections.singleton(Characteristics.UNORDERED);
  }

  static List<SomeEntity> examples() {
    Boolean[][] rows = {
      {true, true, false, false, true},
      {true, false, true, true, false},
      {true, true, false, null, null},
      {false, false, true, null, null}
    };
    List<SomeEntity> result = new ArrayList<>();
    for (int i = 0; i < rows.length; i++) {
      SomeEntity entity = new SomeEntity("Entity " + (i + 1), i * 10);
      for (Property property : Property.values()) {
        Boolean value = rows[i][property.ordinal()];
        if (value != null) {
          entity.properties.put(property, value);
        }
      }
      result.add(entity);
    }
    return result;
  }

  /** Показывает подсчет по свойствам. */
  public static void main(String[] args) {
    List<SomeEntity> entities = examples();
    for (Property property : Property.values()) {
      System.out.println(
          property + ": " + entities.stream().collect(new PropertyCollector(property)));
    }
    System.out.println(
        "Сумма включенных свойств: "
            + entities.stream().mapToLong(SomeEntity::enabledProperties).sum());
    System.out.println(
        "Объектов с баллом от 20: "
            + entities.stream().filter(entity -> entity.hasScoreAtLeast(20)).count());
  }
}
