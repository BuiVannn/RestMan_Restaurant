package buivan.pttk.model;

import java.io.Serializable;

public class User implements Serializable {
    private int id;
    private String fullName;
    private String username;
    private String password;  // Sửa từ passwordHash thành password
    private String email;
    private String role;
    private String phone;

    // Constructor mặc định
    public User() {
    }

    // Constructor đầy đủ
    public User(int id, String fullName, String username, String password,
                String email, String role, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.phone = phone;
    }

    // Getter và Setter cho id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter và Setter cho fullName
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // Getter và Setter cho username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Getter và Setter cho password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Getter và Setter cho email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter và Setter cho role
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Getter và Setter cho phone
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Phương thức toString() để debug
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}


//package buivan.pttk.model;
//
//public class User {
//    private int id;
//    private String fullName;
//    private String username;
//    private String passwordHash;
//    private String email;
//    private String role;
//    private String phone;
//
//    // Constructor mặc định
//    public User() {
//    }
//
//    // Constructor đầy đủ
//    public User(int id, String fullName, String username, String password,
//                String email, String role, String phone) {
//        this.id = id;
//        this.fullName = fullName;
//        this.username = username;
//        this.passwordHash = password;
//        this.email = email;
//        this.role = role;
//        this.phone = phone;
//    }
//
//    // Getter và Setter cho id
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    // Getter và Setter cho fullName
//    public String getFullName() {
//        return fullName;
//    }
//
//    public void setFullName(String fullName) {
//        this.fullName = fullName;
//    }
//
//    // Getter và Setter cho username
//    public String getUsername() {
//        return username;
//    }
//
//    public void setUsername(String username) {
//        this.username = username;
//    }
//
//    public void setPasswordHash(String passwordHash) {
//        this.passwordHash = passwordHash;
//    }
//
//    public String getPasswordHash() {
//        return passwordHash;
//    }
//
//    // Getter và Setter cho email
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    // Getter và Setter cho role
//    public String getRole() {
//        return role;
//    }
//
//    public void setRole(String role) {
//        this.role = role;
//    }
//
//    // Getter và Setter cho phone
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    // Phương thức toString() để debug
//    @Override
//    public String toString() {
//        return "User{" +
//                "id=" + id +
//                ", fullName='" + fullName + '\'' +
//                ", username='" + username + '\'' +
//                ", email='" + email + '\'' +
//                ", role='" + role + '\'' +
//                ", phone='" + phone + '\'' +
//                '}';
//    }
//}
