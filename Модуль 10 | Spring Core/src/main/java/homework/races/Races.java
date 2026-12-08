package homework.races;

import java.util.Scanner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/** Консольный эмулятор скачек. */
public class Races {
  /** Запускает гонку со ставкой. */
  public static void main(String[] args) {
    try (AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(RaceConfig.class);
        Scanner input = new Scanner(System.in)) {
      Race race = context.getBean(RaceService.class).getRace();
      System.out.println("Дистанция: " + race.distance);
      for (int i = 0; i < race.horses.size(); i++) {
        Horse horse = race.horses.get(i);
        System.out.printf(
            "%d. %s — %s, наездник %s%n", i + 1, horse.name, horse.breed, horse.rider.name);
      }

      System.out.println("Выберите номер лошади:");
      int bet = 0;
      while (bet < 1 || bet > race.horses.size()) {
        if (!input.hasNextLine()) {
          return;
        }
        try {
          bet = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException ignored) {
          bet = 0;
        }
        if (bet < 1 || bet > race.horses.size()) {
          System.out.println("Введите номер из списка");
        }
      }

      Horse winner = context.getBean(EmulationService.class).run(race);
      System.out.println("Победитель: " + winner.name);
      System.out.println(
          race.horses.get(bet - 1) == winner ? "Ставка сыграла" : "Ставка не сыграла");
    }
  }
}
