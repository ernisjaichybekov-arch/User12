package dao.Impl;

import dao.UserDao;
import dataBase.DataBase;
import models.User;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class UserDaoImpl implements UserDao {

    @Override
    public String addNewUser(User user) {
        DataBase.users.add(user);
        return " success " + user.getNickName();
    }

    @Override
    public User userUpdateById(Long id, String nickName, String password, String photo) {
        for (User u : DataBase.users) {
            if (u.getId().equals(id)) {
                u.setNickName(nickName);
                u.setPassword(password);
                u.setPhoto(photo);
                return u;
            }
        }
        return null;
    }

    @Override
    public User searchByName(String nickName) {
        return DataBase.users.stream()
                .filter(u -> u.getNickName().equalsIgnoreCase(nickName))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> sortByAge(String order) {
        if (order.equalsIgnoreCase("asc")) {
            return DataBase.users.stream()
                    .sorted(Comparator.comparingInt(User::getAge))
                    .collect(Collectors.toList());
        } else {
            return DataBase.users.stream()
                    .sorted(Comparator.comparingInt(User::getAge).reversed())
                    .collect(Collectors.toList());
        }
    }

    @Override
    public List<User> filterByAge(String condition, int age) {
        if (condition.equals(">")) {
            return DataBase.users.stream()
                    .filter(u -> u.getAge() > age)
                    .collect(Collectors.toList());
        } else if (condition.equals("<")) {
            return DataBase.users.stream()
                    .filter(u -> u.getAge() < age)
                    .collect(Collectors.toList());
        } else {
            System.out.println("Invalid condition! Use '>' or '<'");
            return List.of();

        }
    }
}