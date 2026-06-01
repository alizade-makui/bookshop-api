package ir.alizadeh.bookshopapi.service.impl;

import ir.alizadeh.bookshopapi.exception.BusinessException;
import ir.alizadeh.bookshopapi.model.dto.request.ShoppingCardRequest;
import ir.alizadeh.bookshopapi.model.dto.response.ShoppingCardResponse;
import ir.alizadeh.bookshopapi.model.entity.Book;
import ir.alizadeh.bookshopapi.model.entity.Factor;
import ir.alizadeh.bookshopapi.model.entity.ShoppingCard;
import ir.alizadeh.bookshopapi.model.entity.User;
import ir.alizadeh.bookshopapi.model.enums.Payed;
import ir.alizadeh.bookshopapi.repository.BookRepository;
import ir.alizadeh.bookshopapi.repository.FactorRepository;
import ir.alizadeh.bookshopapi.repository.ShoppingCardRepository;
import ir.alizadeh.bookshopapi.repository.UserRepository;
import ir.alizadeh.bookshopapi.service.ShoppingCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShoppingCardServiceImpl implements ShoppingCardService {

    private final ShoppingCardRepository shoppingCardRepository;
    private final FactorRepository factorRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    @Override
    @Transactional
    public ShoppingCardResponse addShoppingCard(ShoppingCardRequest shoppingCardRequest) {

        User user = userRepository.findById(shoppingCardRequest.getUserId()).orElseThrow(() -> new BusinessException("user.not.found"));

        Book book = bookRepository.findById(shoppingCardRequest.getBookId()).orElseThrow(() -> new BusinessException("book.not.found"));

        Optional<Factor> factorOptional = factorRepository.findByUserAndPayed(user, Payed.UNPAYED);

        Factor factor;
        factor = factorOptional.orElseGet(() -> createFactor(user));
        factorRepository.save(factor);

        ShoppingCard shoppingCard = createShoppingCard(book, factor, shoppingCardRequest);

        ShoppingCard save = shoppingCardRepository.save(shoppingCard);

        return createShoppingCardResponse(save);
    }

    private ShoppingCard createShoppingCard(Book book, Factor factor, ShoppingCardRequest shoppingCardRequest) {
        return ShoppingCard.builder()
                .book(book)
                .factor(factor)
                .count(shoppingCardRequest.getCount())
                .build();
    }

    private Factor createFactor(User user) {
        return Factor.builder()
                .user(user)
                .payed(Payed.UNPAYED)
                .build();
    }

    private ShoppingCardResponse createShoppingCardResponse(ShoppingCard shoppingCard) {
        return ShoppingCardResponse.builder()
                .shoppingCardId(shoppingCard.getId())
                .factorId(shoppingCard.getFactor().getId())
                .build();
    }
}
