package ir.alizadeh.bookshopapi.model.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class Person {

    @NotNull
    private final Long id;

    @NotBlank
    private final String name;

    @Size(max = 20)
    private final String lastName;
}
