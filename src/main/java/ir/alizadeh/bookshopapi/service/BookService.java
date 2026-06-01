package ir.alizadeh.bookshopapi.service;


import ir.alizadeh.bookshopapi.model.dto.request.BookRequest;
import ir.alizadeh.bookshopapi.model.dto.response.BookResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookService {

    BookResponse addBook(BookRequest bookRequest);

    Page<BookResponse> getAll(Pageable pageable);

    List<BookResponse> getBookBySearch(String name);

    BookResponse getById(Long id);

    void deleteById(Long id);
}
