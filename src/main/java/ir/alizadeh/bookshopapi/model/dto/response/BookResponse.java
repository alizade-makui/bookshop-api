package ir.alizadeh.bookshopapi.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class BookResponse {
    private Long id;
    private String name;
    private Long price;
}
