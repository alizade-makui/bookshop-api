package ir.alizadeh.bookshopapi.service.impl;

import ir.alizadeh.bookshopapi.exception.BusinessException;
import ir.alizadeh.bookshopapi.model.dto.request.BookRequest;
import ir.alizadeh.bookshopapi.model.dto.response.BookResponse;
import ir.alizadeh.bookshopapi.model.entity.Book;
import ir.alizadeh.bookshopapi.repository.BookRepository;
import ir.alizadeh.bookshopapi.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public BookResponse addBook(BookRequest bookRequest) {

        Optional<Book> byName = bookRepository.findByName(bookRequest.getName());

        if (byName.isPresent()) {
            throw new BusinessException("book.is.exist");
        }

        Book saveBook = bookRepository.save(createBook(bookRequest));
        return createBookResponse(saveBook);
    }

    @Override
    public Page<BookResponse> getAll(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map((book) -> BookResponse.builder()
                        .id(book.getId())
                        .name(book.getName())
                        .price(book.getPrice())
                        .build()
                );
    }

    @Override
    public List<BookResponse> getBookBySearch(String name) {
        return bookRepository.findByNameContains(name)
                .stream()
                .map((book) -> BookResponse.builder()
                        .id(book.getId())
                        .name(book.getName())
                        .price(book.getPrice())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public BookResponse getById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException("book.not.found"));
        return createBookResponse(book);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException("book.not.found"));
        bookRepository.delete(book);
//        book.setIsDeleted(true);
    }

    private Book createBook(BookRequest bookRequest) {
        return Book.builder()
                .name(bookRequest.getName())
                .price(bookRequest.getPrice())
                .build();
    }

    private BookResponse createBookResponse(Book book) {
        return BookResponse.builder()
                .id(book.getId())
                .name(book.getName())
                .price(book.getPrice())
                .build();
    }
}
