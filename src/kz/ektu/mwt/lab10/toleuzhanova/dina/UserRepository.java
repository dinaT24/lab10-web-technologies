package kz.ektu.mwt.lab10.toleuzhanova.dina;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UserRepository {
    private static final Path FILE = Paths.get("resources", "users.txt");

    private List<User> users;

    // загрузка пользователей из файла формата id;имя;email;дата;город;улица;индекс
    public void load() throws IOException {
        try (Stream<String> lines = Files.lines(FILE, StandardCharsets.UTF_8)) {
            users = lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .map(this::parseLine)
                    .flatMap(Optional::stream)
                    .collect(Collectors.toList());
        }
    }

    // строка разбирается в пользователя; если формат неверный, возвращается пустой Optional
    private Optional<User> parseLine(String line) {
        String[] p = line.split(";", -1);
        if (p.length != 7) {
            System.out.println("Пропущена строка (неверное число полей): " + line);
            return Optional.empty();
        }
        try {
            int id = Integer.parseInt(p[0].trim());
            LocalDate date = LocalDate.parse(p[3].trim());
            Address address = null;
            if (!p[4].isBlank()) {
                address = new Address(p[4].trim(), p[5].trim(), p[6].isBlank() ? null : p[6].trim());
            }
            return Optional.of(new User(id, p[1].trim(), p[2].trim(), date, address));
        } catch (NumberFormatException | DateTimeParseException e) {
            System.out.println("Пропущена строка (ошибка в данных): " + line);
            return Optional.empty();
        }
    }

    public List<User> findAll() {
        return users;
    }

    // поиск первого пользователя, подходящего под условие
    public Optional<User> findFirst(Predicate<User> condition) {
        return users.stream().filter(condition).findFirst();
    }

    public Optional<User> findById(int id) {
        return findFirst(user -> user.getId() == id);
    }

    public Optional<User> findByEmail(String email) {
        return findFirst(user -> user.getEmail().equalsIgnoreCase(email.trim()));
    }
}