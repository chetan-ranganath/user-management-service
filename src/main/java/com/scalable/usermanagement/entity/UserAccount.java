package com.scalable.usermanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserAccount {

    @Id
    @Column(name = "user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer userId;
    @Column(name = "name")
    String name;
    @Column(unique = true , name = "email" )
    String email;
    @Column(name = "phone")
    String phone;
    @Column(name = "created_at")
    String createdAt;
    @Column(name="password")
    String password;
}
