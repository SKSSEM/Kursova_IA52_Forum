package dao;

import java.util.ArrayList;
import java.util.List;
import model.User;

public class UserDao {
    private static List<User> usersDB = new ArrayList<>();

    static {
        usersDB.add(new User(1, "Oleg", "1234"));
        usersDB.add(new User(2, "Vladyk", "6767"));
        usersDB.add(new User(3, "Danechka", "6969"));
    }

    public User loginUser(String username, String password) {
        System.out.println("Система: Спроба входу користувача " + username);
        for (User user : usersDB) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                System.out.println("Система: Вхід успішний!");
                return user;
            }
        }
        System.out.println("Система: Помилка входу. Невірні дані.");
        return null;
    }

    public boolean registerUser(String username, String password) {
        for (User user : usersDB) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Система: Помилка реєстрації. Логін " + username + " вже зайнятий.");
                return false;
            }
        }
        int newId = usersDB.size() + 1;
        usersDB.add(new User(newId, username, password));
        System.out.println("Система: Зареєстровано нового користувача - " + username);
        return true;
    }
}