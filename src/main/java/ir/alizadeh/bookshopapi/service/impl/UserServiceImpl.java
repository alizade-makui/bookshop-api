package ir.alizadeh.bookshopapi.service.impl;

import ir.alizadeh.bookshopapi.exception.BusinessException;
import ir.alizadeh.bookshopapi.model.dto.request.UserLoginRequest;
import ir.alizadeh.bookshopapi.model.dto.request.UserRequest;
import ir.alizadeh.bookshopapi.model.dto.response.UserResponse;
import ir.alizadeh.bookshopapi.model.entity.User;
import ir.alizadeh.bookshopapi.repository.UserRepository;
import ir.alizadeh.bookshopapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse save(UserRequest userRequest) {

        Optional<User> byUsername = userRepository.findByUsername(userRequest.getUsername());

        if (byUsername.isPresent()) {
            throw new BusinessException("Username.is.exist");
        }

        return createUserResponse(userRepository.save(createUser(userRequest)));
    }

    @Override
    public void login(UserLoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new BusinessException("user.not.found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new BusinessException("user.password.not.match");
        }
    }

    @Override
    public void changeUserState(Long id, Boolean state) {

        User user = userRepository.findById(id).orElseThrow(() -> new BusinessException("user.not.found"));
        user.setEnabled(state);
        userRepository.save(user);
    }

    @Override
    public Page<User> getAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    private UserResponse createUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .build();
    }

    private User createUser(UserRequest userRequest) {
        return User.builder()
                .username(userRequest.getUsername())
                .password(userRequest.getPassword())
                .build();
    }
}
