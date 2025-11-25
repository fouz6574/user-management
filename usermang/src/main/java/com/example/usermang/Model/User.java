package com.example.usermang.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name cannot be null")
    @Size(min = 5, message = "name length must be more than 4")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @NotEmpty(message = "username cannot be null")
    @Size(min = 5, message = "username length must be more than 4")
    @Column(columnDefinition = "varchar(20) not null unique")
    private String username;

    @NotEmpty(message = "password cannot be null")
    @Column(columnDefinition = "varchar(50) not null")
    private String password;

    @NotEmpty(message = "email cannot be null")
    @Email(message = "email must be valid")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;

    @NotEmpty(message = "role cannot be null")
    @Pattern(regexp = "^(user|admin)$", message = "role must be user or admin")
    @Column(columnDefinition = "varchar(10) not null")
    private String role;


    @NotNull(message = "age cannot be null")
    @Min(value = 0, message = "age must be integer")
    @Column(columnDefinition = "int not null")
    private Integer age;
}