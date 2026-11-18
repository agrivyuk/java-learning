package collector;

import java.util.EnumMap;
import java.util.Map;

class SomeEntity {
  final String name;
  final int score;
  final Map<Property, Boolean> properties = new EnumMap<>(Property.class);

  SomeEntity(String name, int score) {
    this.name = name;
    this.score = score;
  }

  long enabledProperties() {
    return properties.values().stream().filter(Boolean.TRUE::equals).count();
  }

  boolean hasScoreAtLeast(int minimum) {
    return score >= minimum;
  }
}
