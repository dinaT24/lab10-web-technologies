package kz.ektu.mwt.lab10.toleuzhanova.dina;

// пользователь с заданным условием не найден
public class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) {
        super(message);
    }
}
