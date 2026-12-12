package dataproviders;

import helpers.GetConfigProperties;
import models.User;

import java.util.List;

public final class UsersToLogin {
    private UsersToLogin() {
    }

    private static User load(String alias) {
        String prefix = "user." + alias + ".";
        return new User(
                GetConfigProperties.get(prefix + "name"),
                GetConfigProperties.get(prefix + "role"),
                GetConfigProperties.get(prefix + "email"),
                GetConfigProperties.get(prefix + "password"));
    }

    public static User adminCredentials() {
        return load("admin");
    }

    public static User customerCredentials() {
        return load("customer");
    }

    public static List<User> getUsersToTest() {
        return List.of(adminCredentials(), customerCredentials());
    }
}