package kz.ektu.mwt.lab10.toleuzhanova.dina;

import java.time.LocalDate;
import java.time.Period;

public class UserService {
    private UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // 4.1: если пользователь не найден, возвращается значение по умолчанию
    public String getNameOrDefault(int id) {
        return repository.findById(id)
                .map(User::getName)
                .orElse("Гость");
    }

    // 4.1: если пользователь не найден, выбрасывается исключение
    public User getUserOrThrow(int id) throws UserNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с номером " + id + " не найден"));
    }

    // 4.2: город пользователя, если адрес указан
    public String getCity(String email) {
        return repository.findByEmail(email)
                .flatMap(User::getAddress)
                .map(Address::getCity)
                .filter(city -> !city.isBlank())
                .orElse("адрес не указан");
    }

    // 4.2: почтовый индекс, только если он указан и состоит из 6 цифр
    public String getPostalCode(String email) {
        return repository.findByEmail(email)
                .flatMap(User::getAddress)
                .flatMap(Address::getPostalCode)
                .filter(code -> code.matches("\\d{6}"))
                .map(code -> "индекс " + code)
                .orElse("корректный индекс не указан");
    }

    // 4.2: стаж пользователя на сайте, считается только для давних пользователей (больше года)
    public String getMembership(int id) {
        return repository.findById(id)
                .map(User::getRegistrationDate)
                .map(date -> Period.between(date, LocalDate.now()))
                .filter(period -> period.getYears() >= 1)
                .map(period -> period.getYears() + " г. " + period.getMonths() + " мес.")
                .orElse("пользователь зарегистрирован меньше года назад или не найден");
    }
}