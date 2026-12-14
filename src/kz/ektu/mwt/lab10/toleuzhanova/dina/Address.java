package kz.ektu.mwt.lab10.toleuzhanova.dina;

import java.util.Optional;

public class Address {
    private String city;
    private String street;
    private String postalCode; // может отсутствовать (null)

    public Address(String city, String street, String postalCode) {
        this.city = city;
        this.street = street;
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    // индекс может быть не указан, поэтому возвращается Optional
    public Optional<String> getPostalCode() {
        return Optional.ofNullable(postalCode);
    }

    @Override
    public String toString() {
        return city + ", " + street + getPostalCode().map(code -> ", " + code).orElse("");
    }
}
