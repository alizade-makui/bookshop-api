package ir.alizadeh.bookshopapi.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserResponse {

    private final Long id;

    private final String username;

    public static Builder builder() {            //TODO: impl builder design!
        return new Builder();
    }

    public static class Builder {

        private Long id;
        private String username;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public UserResponse build() {
            return new UserResponse(id, username);
        }
    }
}
