package cat.paucasesnoves.unitat_2.controller;

import cat.paucasesnoves.unitat_2.domain.entity.Book;
import cat.paucasesnoves.unitat_2.domain.enums.Genre;
import cat.paucasesnoves.unitat_2.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping // esto es lo mismo que @GetMapping ("/")
    public List<Book> getBooks() {
        return bookService.getAll();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return bookService.findById(id);
    }

    @GetMapping("/count1/{author}/{genre}")
    public Long countBooksByAuthorAndGenre(
            @PathVariable String author,
            @PathVariable Genre genre) {
        return bookService.countBooksByAuthorGenre(author, genre);
    }

    @GetMapping("/count2/{author}/{genre}")
    public Long countBooksByAuthorAndGenre2(
            @PathVariable String author,
            @PathVariable Genre genre) {
        return bookService.countBooksByAuthorAndGenre(author, genre);
    }





    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.create(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.update(book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
    }


}
