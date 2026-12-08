package homework.races;

class Horse {
  final String name;
  final Rider rider;
  final Breed breed;
  final int speed;

  Horse(String name, Rider rider, Breed breed, int speed) {
    this.name = name;
    this.rider = rider;
    this.breed = breed;
    this.speed = speed;
  }
}
