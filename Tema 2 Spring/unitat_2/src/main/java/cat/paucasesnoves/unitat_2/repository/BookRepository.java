package cat.paucasesnoves.unitat_2.repository;

import cat.paucasesnoves.unitat_2.domain.entity.Book;
import cat.paucasesnoves.unitat_2.domain.enums.Genre;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/*
    Repository de Book
    Extenem l'interface JPARepository
    Genera automaticament un futime de querys
        - findAll() -> Select * from ...
        - findByID -> Select * from where id = ...
        - save (T entity) -> Insert&Update
        - delete (T entity) -> Delete
        - deleteById (ID id ) -> Delete
        - count() -> Select count(*) from ...
        - existsById() ->
        - findAll (Sort sort) -> Select * from ... order by "sort"
        - findAll(Pageable pageable) -> select * from ... limit
 */

/*
los metodos tienen que devolver solo lo que queremos
 */

/*JpaRepository <T Entity, ID id>   */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
  /* Metodes derivats del NOM (Spring els implementa totsol

     */

  // Select * from BOOK where isbn = ?;
  Book findByIsbn(String isbn);

  // Select * from BOOK where autor = ?;
  List<Book> findByAuthor(String author);

  // Select * from BOOK where autor = ? LIMIT inici_pagina, fi_pagina;
  // Select * from BOOK where autor = ? LIMIT ?, OFFSET mida_pagina;
  List<Book> findByAuthor(String author, Pageable pageable);

  // Select * from BOOK where title like '%keyword%'
  List<Book> findByTitleContaining(String title);

  // Select * from BOOK where genre = ? Order by published_date desc
  List<Book> findByGenreOrderByPublishedDateDesc(Genre genre);

  // COMPLEX QUERYS

  //

  @Query("select b from Book b where YEAR(b.publishedDate) = :year")
  List<Book> findByPublishedinYear(@Param("year") int year);



 long countByAuthorAndGenre(String author, Genre genre);

  @Query(
    "select count(b) from Book b where b.author = :author and b.genre = :genre"
  )
  long countBooksByAuthorAndGenre(
    @Param("author") String author,
    @Param("genre") Genre genre
  );

  /* LLENGUATGE JPQL (Variant de SPRING JPA DE SQL )
    JPQL no te limit hem de fer una query nativa
    shi hi ha funcionalitats no incloses a JPQL quer requerim, cal fer una nativeQuery, intentar evitar
    les natives s'hauran de modificar al canviar de base de dades
     */
  @Query(
    value = "SELECT * FROM BOOK WHERE author LIKE ?1 LIMIT 5",
    nativeQuery = true
  )
  List<Book> searchTop5ByAuthor(String author);

  @Query(
    value = "SELECT * FROM BOOK WHERE author LIKE ?1 LIMIT 5",
    nativeQuery = true
  )
  List<Book> searchTop5ByAuthorNative(String author);

  Object findByAuthor(String author, PageRequest of);
}
