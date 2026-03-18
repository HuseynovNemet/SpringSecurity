package com.jetacademy.springsecurity.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@Data
public class UserEntity {

    @Id
    @GeneratedValue
    Long id;
    @Column(unique = true)
    String name;
    String surname;
    String password;
    Double balance;
    String email;


}
