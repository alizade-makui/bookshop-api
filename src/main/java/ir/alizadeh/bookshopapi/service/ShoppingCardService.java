package ir.alizadeh.bookshopapi.service;


import ir.alizadeh.bookshopapi.model.dto.request.ShoppingCardRequest;
import ir.alizadeh.bookshopapi.model.dto.response.ShoppingCardResponse;

public interface ShoppingCardService {

    ShoppingCardResponse addShoppingCard(ShoppingCardRequest shoppingCardRequest);
}
