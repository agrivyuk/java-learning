package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/** Примеры запросов к книгам. */
public class CollectionToStream {
  /** Выводит результаты запросов. */
  public static void main(String[] args) {
    Author anna = new Author("Анна", (short) 32);
    Author ivan = new Author("Иван", (short) 40);
    Book[] books = {
      new Book("Север", 310, anna),
      new Book("Город", 180, ivan),
      new Book("Письма", 180, anna, ivan)
    };
    Comparator<Book> byPages = Comparator.comparingInt(book -> book.numberOfPages);

    System.out.println(
        "Есть книга длиннее 200 страниц: "
            + Arrays.stream(books).anyMatch(book -> book.numberOfPages > 200));
    System.out.println(
        "Все книги длиннее 200 страниц: "
            + Arrays.stream(books).allMatch(book -> book.numberOfPages > 200));
    Arrays.stream(books)
        .max(byPages)
        .ifPresent(book -> System.out.println("Самая длинная: " + book.title));
    Arrays.stream(books)
        .min(byPages)
        .ifPresent(book -> System.out.println("Самая короткая: " + book.title));

    List<String> singleAuthor =
        Arrays.stream(books)
            .filter(book -> book.authors.size() == 1)
            .peek(book -> System.out.println("После фильтра: " + book.title))
            .map(book -> book.title)
            .collect(Collectors.toList());
    System.out.println("Книги одного автора: " + singleAuthor);

    List<String> titles =
        Arrays.stream(books)
            .sorted(byPages.thenComparing(book -> book.title))
            .map(book -> book.title)
            .collect(Collectors.toList());
    titles.forEach(System.out::println);

    List<String> authorNames =
        Arrays.stream(books)
            .flatMap(book -> book.authors.stream())
            .distinct()
            .map(author -> author.name)
            .collect(Collectors.toList());
    System.out.println("Авторы книг: " + authorNames);

    Author mila = new Author("Мила", (short) 29);
    Author[] authors = {anna, ivan, mila};
    for (Author author : authors) {
      Optional<String> title = author.books.stream().max(byPages).map(book -> book.title);
      System.out.println(author.name + ": " + title.orElse("книг нет"));
    }
  }
}
