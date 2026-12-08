package homework.races;

import java.util.Collections;
import java.util.List;

class RaceService {
  private final HorseService horses;

  RaceService(HorseService horses) {
    this.horses = horses;
  }

  Race getRace() {
    List<Horse> entrants = horses.all();
    Collections.shuffle(entrants);
    return new Race(entrants, 80);
  }
}
