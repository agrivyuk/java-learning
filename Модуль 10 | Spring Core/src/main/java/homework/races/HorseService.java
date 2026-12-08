package homework.races;

import java.util.ArrayList;
import java.util.List;

class HorseService {
  private final List<Horse> horses;

  HorseService(List<Horse> horses) {
    this.horses = horses;
  }

  List<Horse> all() {
    return new ArrayList<>(horses);
  }
}
