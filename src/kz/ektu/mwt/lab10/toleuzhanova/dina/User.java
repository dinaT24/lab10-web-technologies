package kz.ektu.mwt.lab10.toleuzhanova.dina;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class User {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private int id;
    private String name;
    private String email;
    private LocalDate registrationDate;
    private Address address; // может отсутствовать (null)

    public User(int id, String name, String email, LocalDate registrationDate, Address address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.registrationDate = registrationDate;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    // адрес может быть не указан, поэтому возвращается Optional
    public Optional<Address> getAddress() {
        return Optional.ofNullable(address);
    }

    @Override
    public String toString() {
        return "№" + id + " " + name + " (" + email + "), зарегистрирован " + registrationDate.format(FORMAT)
                + ", адрес: " + getAddress().map(Address::toString).orElse("не указан");
    }
}
