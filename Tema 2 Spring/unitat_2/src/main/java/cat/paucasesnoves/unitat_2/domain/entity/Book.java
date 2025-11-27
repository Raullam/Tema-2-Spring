package cat.paucasesnoves.unitat_2.domain.entity;

import cat.paucasesnoves.unitat_2.domain.enums.Genre;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
  name = "BOOK",
  uniqueConstraints = { @UniqueConstraint(columnNames = { "title", "author" }) }
)
public class Book {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @Column(nullable = false, length = 100)
  private String title;

  @Column(nullable = false, length = 100)
  private String author;

  @Column(nullable = false, length = 13, unique = true)
  private String isbn;

  /* No es necessari posar @Column a totes les columnes
   * Sols es posa quan es vol modifica alguna cosa.
   * Hibernate per defecte aplica els tipus a la bd segons el tipus de dada de l'atribut.
   *  - Ex: String -> VARCHAR(255)
   *  - Ex: int -> INTEGER
   *  - Ex: long -> BIGINT
   *  - Ex: boolean -> BOOLEAN
   *  - LocalDate -> DATE
   *  - LocalDateTime -> TIMESTAMP
   */

  @Column(name = "published_date")
  private LocalDate publishedDate;

  // Per defecte es ordinal, pero en aquest cas no exiteix ordre entre els generes literaris
  // si fos aigua calenta aigua teba i aigua freda si pot deixarse com a ordinal
  @Enumerated(EnumType.STRING)
  private Genre genre;

  //Atributs derivats
  // SENSE PERSISTENCIA, NO ES GUARDA A LA BASE DE DADES
  @Transient
  private BigDecimal currentPrice;

  // Constructuctor
  public Book() {}

  public Book(
    String title,
    String author,
    String isbn,
    LocalDate publishedDate,
    Genre genre
  ) {
    this.title = title;
    this.author = author;
    this.isbn = isbn;
    this.publishedDate = publishedDate;
    this.genre = genre;
    this.currentPrice = BigDecimal.ZERO;
  }

  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }

  public LocalDate getPublishedDate() {
    return publishedDate;
  }

  public void setPublishedDate(LocalDate publishedDate) {
    this.publishedDate = publishedDate;
  }

  public Genre getGenre() {
    return genre;
  }

  public void setGenre(Genre genre) {
    this.genre = genre;
  }

  public BigDecimal getCurrentPrice() {
    return currentPrice;
  }

  public void setCurrentPrice(BigDecimal currentPrice) {
    this.currentPrice = currentPrice;
  }
}
