package ir.alizadeh.bookshopapi.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class UserLoginRequest {
    private String username;
    private String password;
}
