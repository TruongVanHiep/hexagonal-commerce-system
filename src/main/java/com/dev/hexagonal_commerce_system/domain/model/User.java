package com.dev.hexagonal_commerce_system.domain.model;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {

	Long id;

	String username;

	String email;

	String password;

	String role;

	String address;

}
