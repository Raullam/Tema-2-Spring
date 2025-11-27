package cat.paucasesnoves.unitat_2.service;

import cat.paucasesnoves.unitat_2.domain.entity.Book;
import cat.paucasesnoves.unitat_2.domain.enums.Genre;
import cat.paucasesnoves.unitat_2.repository.BookRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class BookService {
  private BookRepository bookRepository;
  private Random random = new Random();

  @Autowired
  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  // Crud basic

  //Troba tots els llibre
  public List<Book> findAll() {
    return bookRepository.findAll();
  }

  public Book insert(Long id, Book book) {
    return bookRepository
            .findById(id)
            .map(
                    b -> {
                      b.setTitle(book.getTitle()); // actualitzam
                      b.setAuthor(book.getAuthor());
                      b.setIsbn(book.getIsbn());
                      b.setGenre(book.getGenre());
                      b.setPublishedDate(book.getPublishedDate());

                      return bookRepository.save(b); // <- commitam canvis
                    }
            )
            .orElseGet(null);
  }
  public Book create(Book book) {
    return bookRepository.save(book);
  }

  // pedir esta no esta bien
  public Book creteForId(Long id, Book book) {
    return bookRepository.save(book);
  }

  public Book update(Book book) {
    return bookRepository.save(book);
  }

  // NO HACERLO ASI, HACERLO POR ID SIEMPRE
  public void delete(Book book) {
    bookRepository.delete(book);
    // este tiene un problema
    // tienen que pasar la instancia del objeto completo,
    // si el objeto libro no tiene todos los datos dara error
    //por ejemplo si un usuario no tiene aceso a todos los datos de un libro al ponerlo no ira bien
  }

  public void deleteById(long id) {
    bookRepository.deleteById(id);
  }

  // Select * from BOOK where id = ?;
  public Book findById(long id) {
    return bookRepository
            .findById(id)
            .map(this::updateCurrentPrice)
            .orElse(null);
    // .map(this::updateCurrentPrice) por cada uno ejecuta la funcion que pone el precio a cada book
    // this hacer referencia a la clase actual y updateCurrentPrice es el metodo que crea el precio
  }

  //SIMULAR PREU
  // como currentPrice no es un campo obligatorio en el constructor
  // podemos crear un metodo especifico para actualizarlo
  public Book updateCurrentPrice(Book book) {
    if (book != null) {
      BigDecimal newPrice = BigDecimal
              .valueOf(10 + (90 * random.nextDouble()))
              .setScale(2, RoundingMode.HALF_UP);
      book.setCurrentPrice(newPrice);
      return bookRepository.save(book);
    } else {
      return null;
    }
  }

  /// ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
  public List<Book> getAll() {
    List<Book> books = bookRepository.findAll();
    return addSimulatedPrices(books);
  }

  //SIMULAR PREU
  private List<Book> addSimulatedPrices(List<Book> books) {
    books.forEach(this::updateCurrentPrice);
    return books;
  }

  private Book addSimulatedPrice(Book book) {
    updateCurrentPrice(book);
    return book;
  }

  /// ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

  public Book findByIsbn(String isbn) {
    return addSimulatedPrice(bookRepository.findByIsbn(isbn));
  }

  //
  public List<Book> findByAuthor(String author) {
    return addSimulatedPrices(bookRepository.findByAuthor(author));
  }

  public List<Book> searchByTitle(String keyword) {
    return addSimulatedPrices(bookRepository.findByTitleContaining(keyword));
  }

  public List<Book> findByGenreOrderByPublishedDateDesc(Genre genre) {
    return addSimulatedPrices(
            bookRepository.findByGenreOrderByPublishedDateDesc(genre)
    );
  }

  public List<Book> getBooksinYear(int year) {
    return addSimulatedPrices(bookRepository.findByPublishedinYear(year));
  }

  public long countBooksByAuthorAndGenre(String author, Genre genre) {
    return bookRepository.countBooksByAuthorAndGenre(author, genre);
  }

  public long countBooksByAuthorGenre(String author, Genre genre) {
    return bookRepository.countByAuthorAndGenre(author, genre);
  }

  /* PÀGINACIÓ NATIVA O PER PAGEABLE*/

  public List<Book> searchTop5ByAuthorNative(String name) {
    return addSimulatedPrices(bookRepository.searchTop5ByAuthorNative(name));
  }
  //   public List<Book> getTop5ByAuthor(String author) {
  //     return addSimulatedPrices(
  //       bookRepository.findByAuthor(author, (Pageable) PageRequest.of(0, 5))
  //     );
  //   }

}

// EXAMEN
// 2 entidades con una reacion
//hacer una consulta manual
//nosotros crear alguna
// i crear un servicio
//query nativa sale alguna en el examen
