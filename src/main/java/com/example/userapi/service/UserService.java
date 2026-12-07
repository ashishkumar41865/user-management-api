package com.example.userapi.service;

import com.example.userapi.dto.UserRequest;
import com.example.userapi.dto.UserResponse;
import com.example.userapi.exception.DuplicateResourceException;
import com.example.userapi.exception.ResourceNotFoundException;
import com.example.userapi.model.User;
import com.example.userapi.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserResponse create(UserRequest req) {
        if (repository.existsByEmailIgnoreCase(req.email())) {
            throw new DuplicateResourceException("Email already in use: " + req.email());
        }
        User user = new User();
        apply(user, req);
        return UserResponse.from(repository.save(user));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return repository.findAll().stream().map(UserResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return UserResponse.from(getOrThrow(id));
    }

    public UserResponse update(Long id, UserRequest req) {
        User user = getOrThrow(id);
        if (repository.existsByEmailIgnoreCaseAndIdNot(req.email(), id)) {
            throw new DuplicateResourceException("Email already in use: " + req.email());
        }
        apply(user, req);
        return UserResponse.from(repository.save(user));
    }

    public void delete(Long id) {
        repository.delete(getOrThrow(id));
    }

    private User getOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    private void apply(User user, UserRequest req) {
        user.setName(req.name().trim());
        user.setEmail(req.email().trim().toLowerCase());
        user.setAge(req.age());
    }
}
