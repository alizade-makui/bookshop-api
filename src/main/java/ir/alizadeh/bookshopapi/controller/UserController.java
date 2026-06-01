package ir.alizadeh.bookshopapi.controller;

import ir.alizadeh.bookshopapi.model.dto.request.UserLoginRequest;
import ir.alizadeh.bookshopapi.model.dto.request.UserRequest;
import ir.alizadeh.bookshopapi.model.dto.response.UserResponse;
import ir.alizadeh.bookshopapi.model.entity.User;
import ir.alizadeh.bookshopapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> addUser(@RequestBody @Valid UserRequest userRequest) {
        return ResponseEntity.ok(userService.save(userRequest));
    }

    @GetMapping("/login")
    public ResponseEntity<Void> login(@RequestBody @Valid UserLoginRequest request) {
        userService.login(request);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/enabled/{id}/{state}")
    public ResponseEntity<Void> changeUserState(@PathVariable Long id, @PathVariable Boolean state) {
        userService.changeUserState(id, state);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<User>> getAll(Pageable pageable) {
        return ResponseEntity.ok(userService.getAll(pageable));
    }
}
