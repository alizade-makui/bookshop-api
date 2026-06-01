package ir.alizadeh.bookshopapi.controller;


import ir.alizadeh.bookshopapi.model.dto.request.BookRequest;
import ir.alizadeh.bookshopapi.model.dto.response.BookResponse;
import ir.alizadeh.bookshopapi.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@RequestBody @Valid BookRequest book) {
        BookResponse bookResponse = bookService.addBook(book);
        return new ResponseEntity<>(bookResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<BookResponse>> getAllBooks(Pageable pageable) {
        return ResponseEntity.ok(bookService.getAll(pageable));
    }

    @GetMapping("/{name}")
    public ResponseEntity<List<BookResponse>> getBookBySearch(@PathVariable String name) {
        return ResponseEntity.ok(bookService.getBookBySearch(name));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<BookResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> getBookBySearch(@PathVariable Long id) {
        bookService.deleteById(id);
        return ResponseEntity.ok("عملیات حذف با موفقیت انجام شد");
    }
}
