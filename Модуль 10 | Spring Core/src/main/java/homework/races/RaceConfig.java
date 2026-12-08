package homework.races;

import java.util.Arrays;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class RaceConfig {
  @Bean
  HorseService horseService() {
    return new HorseService(
        Arrays.asList(
            new Horse("Искра", new Rider("Анна"), Breed.ARABIAN, 8),
            new Horse("Ветер", new Rider("Олег"), Breed.MUSTANG, 7),
            new Horse("Комета", new Rider("Ирина"), Breed.THOROUGHBRED, 8)));
  }

  @Bean
  RaceService raceService(HorseService horses) {
    return new RaceService(horses);
  }

  @Bean
  EmulationService emulationService() {
    return new EmulationService();
  }
}
