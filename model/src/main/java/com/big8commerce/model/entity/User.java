package com.big8commerce.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Table(name = "user")
@Entity
@Data
public class User {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "email")
    private String email;

    @Column(name = "logout_at")
    private Date logoutAt;

}
