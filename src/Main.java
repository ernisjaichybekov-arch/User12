import dao.Impl.UserDaoImpl;
import dao.UserDao;
import enums.Gender;
import models.User;
import service.Impl.UserServiceImpl;
import service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
        UserDao userDao = new UserDaoImpl();
        User user1 = new User(1L,"ernis1","ernis11",17,"bbbb", Gender.MALE);
        User user2 = new User(2L,"ernis2","ernis22",18,"vvvv", Gender.FEMALE);
        User user3 = new User(3L,"ernis3","ernis33",19,"cccc", Gender.MALE);

                Scanner scanner = new Scanner(System.in);

                while (true) {
                    System.out.println("\n=== Instagram Menu ===");
                    System.out.println("1.Жаңы колдонуучуну кошуу");
                    System.out.println("2. Колдонуучуну ID боюнча жаңыртуу");
                    System.out.println("3. Аты боюнча колдонуучуну издеңиз");
                    System.out.println("4. Жашы боюнча сорттоо");
                    System.out.println("5. Жашы боюнча чыпкалоо");
                    System.out.println("6. Чыгыңыз");
                    System.out.print("Choose option: ");

                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    switch (choice) {
                        case 1 -> {
                            System.out.print("Enter ID: ");
                            Long id = scanner.nextLong();
                            scanner.nextLine();

                            System.out.print("Enter Nickname: ");
                            String nickName = scanner.nextLine();

                            System.out.print("Enter Password: ");
                            String password = scanner.nextLine();

                            System.out.print("Enter Age: ");
                            int age = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Enter Photo: ");
                            String photo = scanner.nextLine();

                            System.out.print("Enter Gender (MALE/FEMALE): ");
                            String genderStr = scanner.nextLine().toUpperCase();
                            Gender gender = Gender.valueOf(genderStr);

                            User user = new User(id, nickName, password, age, photo, gender);
                            System.out.println(userService.addNewUser(user));
                        }
                        case 2 -> {
                            System.out.print("Enter ID: ");
                            Long id = scanner.nextLong();
                            scanner.nextLine();

                            System.out.print("Enter new Nickname: ");
                            String nickName = scanner.nextLine();

                            System.out.print("Enter new Password: ");
                            String password = scanner.nextLine();

                            System.out.print("Enter new Photo: ");
                            String photo = scanner.nextLine();

                            User updated = userService.userUpdateById(id, nickName, password, photo);
                            System.out.println("Updated user: " + updated);
                        }
                        case 3 -> {
                            System.out.print("Enter Nickname to search: ");
                            String nickName = scanner.nextLine();
                            User user = userService.searchByName(nickName);
                            System.out.println("Found: " + user);
                        }
                        case 4 -> {
                            System.out.print("Enter sort type (asc/desc): ");
                            String type = scanner.nextLine();
                            System.out.println("Sorted result: ");
                            System.out.println(userService.sortByAge(type));
                        }
                        case 5 -> {
                            System.out.print("Enter filter type (> or <): ");
                            String type = scanner.nextLine();

                            System.out.print("Enter age: ");
                            int age = scanner.nextInt();

                            System.out.println(userService.filterByAge(type, age));
                        }
                        case 6 -> {
                            System.out.println("Exiting...");
                            return;
                        }
                        default -> System.out.println("Invalid option!");
                    }
                }
            }
        }