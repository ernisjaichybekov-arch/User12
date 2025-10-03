package service.Impl;

import dao.Impl.UserDaoImpl;
import dao.UserDao;
import models.User;
import service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {

        private final UserDao userDao = new UserDaoImpl();

        @Override
        public String addNewUser(User user) {
            try {
                return userDao.addNewUser(user);
            } catch (Exception e) {
                return "Error while adding user: " + e.getMessage();
            }
        }

        @Override
        public User userUpdateById(Long id, String nickName, String password, String photo) {
            try {
                return userDao.userUpdateById(id, nickName, password, photo);
            } catch (Exception e) {
                System.out.println("Error updating user: " + e.getMessage());
                return null;
            }
        }

        @Override
        public User searchByName(String nickName) {
            try {
                return userDao.searchByName(nickName);
            } catch (Exception e) {
                System.out.println("Error searching user: " + e.getMessage());
                return null;
            }
        }

        @Override
        public List<User> sortByAge(String order) {
            try {
                return userDao.sortByAge(order);
            } catch (Exception e) {
                System.out.println("Error sorting users: " + e.getMessage());
                return List.of();
            }
        }

        @Override
        public List<User> filterByAge(String condition, int age) {
            try {
                return userDao.filterByAge(condition, age);
            } catch (Exception e) {
                System.out.println("Error filtering users: " + e.getMessage());
                return List.of();
            }
        }
    }