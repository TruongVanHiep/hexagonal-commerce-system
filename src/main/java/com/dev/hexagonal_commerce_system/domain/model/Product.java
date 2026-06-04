package com.dev.hexagonal_commerce_system.domain.model;

import lombok.*;
import lombok.experimental.FieldDefaults;
import com.dev.hexagonal_commerce_system.domain.model.User;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Product {

	Long id;
	
	String name;
	
	String image;

	Category category;
	
	int quantity;

	int price;
	
	int weight;
	
	String description;

	User customer;

}
