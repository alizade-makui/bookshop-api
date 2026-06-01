package ir.alizadeh.bookshopapi.controller;

import ir.alizadeh.bookshopapi.model.dto.request.ShoppingCardRequest;
import ir.alizadeh.bookshopapi.model.dto.response.ShoppingCardResponse;
import ir.alizadeh.bookshopapi.service.ShoppingCardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shopping-card")
@RequiredArgsConstructor
public class ShoppingCardController {

    private final ShoppingCardService shoppingCardService;

    @PostMapping
    ResponseEntity<ShoppingCardResponse> addBook(@RequestBody @Valid ShoppingCardRequest request) {
        return ResponseEntity.ok(shoppingCardService.addShoppingCard(request));
    }
}
