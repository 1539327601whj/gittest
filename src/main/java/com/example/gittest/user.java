package com.example.gittest;
import java.util.*;
import java.util.stream.Collectors;


class User {
    private String name;
    private int age;
    private String role;
    private String status;

    public User(String name, int age, String role, String status) {
        this.name = name;
        this.age = age;
        this.role = role;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }
}
public class user {

    public class UserAnalyzer {
        public static void main(String[] args) {
            // 模拟从数据库查出来的 List（实际开发可以用 JDBC/MyBatis）
            List<User> users = Arrays.asList(
                    new User("Alice", 25, "ADMIN", "ACTIVE"),
                    new User("Bob", 17, "USER", "ACTIVE"),
                    new User("Charlie", 30, "USER", "INACTIVE"),
                    new User("David", 15, "ADMIN", "ACTIVE"),
                    new User("Eve", 22, "USER", "ACTIVE")
            );

            // 使用 Stream + Lambda 处理逻辑
            List<String> result = users.stream()
                    .filter(u -> "ACTIVE".equals(u.getStatus())) // 只要活跃的
                    .filter(u -> u.getAge() >= 18)               // 只要成年的
                    .filter(u -> "ADMIN".equals(u.getRole()))    // 只要管理员
                    .map(User::getName)                          // 只取名字
                    .collect(Collectors.toList());

            System.out.println("符合条件的管理员: " + result);
        }
    }
}
