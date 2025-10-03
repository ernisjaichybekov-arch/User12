package dao;

import models.User;

import java.util.List;

public interface UserDao {
    String addNewUser(User user);
    User userUpdateById(Long id, String nickName, String password, String photo);
    User searchByName(String nickName);
    List<User> sortByAge(String ascOrDesc);
    List<User> filterByAge(String condition, int age);

}