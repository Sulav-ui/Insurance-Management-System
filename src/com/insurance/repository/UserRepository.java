package com.insurance.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.insurance.model.User;

public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public void save(User user) {
        users.add(user);
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public Optional<User> findById(int userId) {
        return users.stream()
                .filter(user -> user.getUserId() == userId)
                .findFirst();
    }

    public Optional<User> findByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername()
                        .equalsIgnoreCase(username))
                .findFirst();
    }

    public boolean update(User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId()
                    == updatedUser.getUserId()) {

                users.set(i, updatedUser);
                return true;
            }
        }
        return false;
    }

    public boolean deleteById(int userId) {
        return users.removeIf(
                user -> user.getUserId() == userId
        );
    }

}
