package streams;

import java.util.Arrays;
import java.util.List;

class Book {
  final String title;
  final List<Author> authors;
  final int numberOfPages;

  Book(String title, int numberOfPages, Author... authors) {
    this.title = title;
    this.numberOfPages = numberOfPages;
    this.authors = Arrays.asList(authors);
    this.authors.forEach(author -> author.books.add(this));
  }
}
