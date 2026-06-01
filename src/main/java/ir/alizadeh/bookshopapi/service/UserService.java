package ir.alizadeh.bookshopapi.service;

import ir.alizadeh.bookshopapi.model.dto.request.UserLoginRequest;
import ir.alizadeh.bookshopapi.model.dto.request.UserRequest;
import ir.alizadeh.bookshopapi.model.dto.response.UserResponse;
import ir.alizadeh.bookshopapi.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserResponse save(UserRequest userRequest);

    void login(UserLoginRequest request);

    void changeUserState(Long id, Boolean state);

    Page<User> getAll(Pageable pageable);
}
