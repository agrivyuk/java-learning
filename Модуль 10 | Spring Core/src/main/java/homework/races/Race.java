package homework.races;

import java.util.List;

class Race {
  final List<Horse> horses;
  final int distance;

  Race(List<Horse> horses, int distance) {
    this.horses = horses;
    this.distance = distance;
  }
}
