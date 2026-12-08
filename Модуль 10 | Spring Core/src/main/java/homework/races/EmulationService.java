package homework.races;

import java.util.Random;

class EmulationService {
  private final Random random = new Random();

  // двигаем лошадей до финиша
  Horse run(Race race) {
    int[] positions = new int[race.horses.size()];
    while (true) {
      int leader = 0;
      for (int i = 0; i < positions.length; i++) {
        Horse horse = race.horses.get(i);
        positions[i] += horse.speed + random.nextInt(8);
        System.out.printf("%s: %d м  ", horse.name, positions[i]);
        if (positions[i] > positions[leader]) {
          leader = i;
        }
      }
      System.out.println();
      if (positions[leader] >= race.distance) {
        return race.horses.get(leader);
      }
    }
  }
}
