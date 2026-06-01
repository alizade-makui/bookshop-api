package ir.alizadeh.bookshopapi.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class ShoppingCardResponse {

    private final Long shoppingCardId;

    private final Long factorId;
}
