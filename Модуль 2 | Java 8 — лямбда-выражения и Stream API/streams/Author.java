package streams;

import java.util.ArrayList;
import java.util.List;

class Author {
  final String name;
  final short age;
  final List<Book> books = new ArrayList<>();

  Author(String name, short age) {
    this.name = name;
    this.age = age;
  }
}
