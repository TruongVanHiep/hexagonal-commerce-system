package com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper;

import com.dev.hexagonal_commerce_system.domain.model.User;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.input.rest.data.request.UserRequest;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.input.rest.data.response.UserResponse;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ModelMapper mapper;

    public User toUser(UserEntity entity){
        return mapper.map(entity, User.class);
    }

    public UserEntity toUserEntity(User user){
        return mapper.map(user, UserEntity.class);
    }

}