//package com.dev.hexagonal_commerce_system.infrastructure.adapters.input;
//
//import com.dev.hexagonal_commerce_system.application.ports.input.CreateUserUseCase;
//import com.dev.hexagonal_commerce_system.application.ports.input.DeleteUserUseCase;
//import com.dev.hexagonal_commerce_system.application.ports.input.GetUserUseCase;
//import com.dev.hexagonal_commerce_system.application.ports.input.UpdateUserUseCase;
//import com.dev.hexagonal_commerce_system.domain.model.User;
//import com.dev.hexagonal_commerce_system.infrastructure.adapters.input.rest.data.request.UserRequest;
//import com.dev.hexagonal_commerce_system.infrastructure.adapters.input.rest.data.response.UserResponse;
//import lombok.AccessLevel;
//import lombok.RequiredArgsConstructor;
//import lombok.experimental.FieldDefaults;
//import org.modelmapper.ModelMapper;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/api/users")
//@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
//public class UserRestAdapter {
//    CreateUserUseCase createUserUseCase;
//    UpdateUserUseCase updateUserUseCase;
//    DeleteUserUseCase deleteUserUseCase;
//    GetUserUseCase getUserUseCase;
//    ModelMapper mapper;
//
//    @PostMapping
//    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest userRequest){
//        User user = mapper.map(userRequest, User.class);
//        user = createUserUseCase.createUser(user);
//        return new ResponseEntity<>(mapper.map(user, UserResponse.class), HttpStatus.CREATED);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Boolean> updateUser(@PathVariable("id") Long userId,@RequestBody UserRequest userRequest){
//        boolean result = updateUserUseCase.updateUser(userId, mapper.map(userRequest, User.class));
//        return new ResponseEntity<>(result, HttpStatus.OK);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Boolean> deleteUser(@PathVariable("id") Long userId){
//        boolean result = deleteUserUseCase.deleteUserById(userId);
//        return new ResponseEntity<>(result, HttpStatus.OK);
//    }
//
//
//    @GetMapping("/{id}")
//    public ResponseEntity<UserResponse> getUserById(@PathVariable("id") Long userId){
//        User user = getUserUseCase.getUserById(userId);
//        return new ResponseEntity<>(mapper.map(user, UserResponse.class), HttpStatus.OK);
//    }
//
//    @GetMapping
//    public ResponseEntity<List<UserResponse>> getAllUsers(){
//        List<UserResponse> users = getUserUseCase.getAllUsers().stream()
//                .map(user -> mapper.map(user, UserResponse.class))
//                .toList();
//        return new ResponseEntity<>(users, HttpStatus.OK);
//    }
//
//}
