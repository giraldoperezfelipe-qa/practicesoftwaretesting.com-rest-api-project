package models;

import lombok.NonNull;

public record User(String name, String role, String email, String password) {
    @NonNull
    public String toString() {
        return role;
    }
}