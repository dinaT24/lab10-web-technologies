package kz.ektu.mwt.lab10.toleuzhanova.dina;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.Scanner;

public class Lab10App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserRepository repository = new UserRepository();
        try {
            repository.load();
        } catch (NoSuchFileException e) {
            System.out.println("Ошибка: файл не найден - " + e.getFile());
            return;
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }
        UserService service = new UserService(repository);
        System.out.println("Загружено пользователей: " + repository.findAll().size());

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("===== Лабораторная работа 10, вариант 4 (Optional) =====");
            System.out.println("1. Показать всех пользователей");
            System.out.println("2. Имя по номеру (значение по умолчанию)");
            System.out.println("3. Пользователь по номеру (исключение, если нет)");
            System.out.println("4. Город пользователя по email");
            System.out.println("5. Почтовый индекс пользователя по email");
            System.out.println("6. Стаж пользователя по номеру");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        repository.findAll().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.println("Имя: " + service.getNameOrDefault(readId(scanner)));
                        break;
                    case "3":
                        System.out.println(service.getUserOrThrow(readId(scanner)));
                        break;
                    case "4":
                        System.out.println("Город: " + service.getCity(readEmail(scanner)));
                        break;
                    case "5":
                        System.out.println("Почтовый индекс: " + service.getPostalCode(readEmail(scanner)));
                        break;
                    case "6":
                        System.out.println("Стаж: " + service.getMembership(readId(scanner)));
                        break;
                    case "0":
                        running = false;
                        System.out.println("Работа завершена");
                        break;
                    default:
                        System.out.println("Ошибка: пункта \"" + choice + "\" нет в меню");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: номер пользователя должен быть целым числом");
            } catch (UserNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static int readId(Scanner scanner) {
        System.out.print("Введите номер пользователя: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static String readEmail(Scanner scanner) {
        System.out.print("Введите email: ");
        return scanner.nextLine();
    }
}