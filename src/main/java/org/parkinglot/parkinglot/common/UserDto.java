package org.parkinglot.parkinglot.common;

public class UserDto {
    Long id;
    String username;
String email;
String password;

    public UserDto(Long id, String username, String Email, String Password) {
        this.id = id;
        this.username = username;
        this.email = Email;
        this.password = Password;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
