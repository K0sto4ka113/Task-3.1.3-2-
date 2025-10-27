package ru.kata.spring.boot_security.demo.service;

import ru.kata.spring.boot_security.demo.entity.User;

import java.util.List;

public interface UserService {

        List<User> findAllUsers();
        User findUserById(Long id);
        User findUserByEmail(String email);
        boolean existsUserByEmail(String email);
        User createUser(User user);
        void updateUser(User user);
        void deleteUser(Long id);
}
