package com.nguyendat.myproject.controller;

import com.nguyendat.myproject.dto.request.APIResponse;
import com.nguyendat.myproject.dto.request.UserCreateRequest;
import com.nguyendat.myproject.dto.request.UserUpdateRequest;
import com.nguyendat.myproject.dto.response.UserResponse;
import com.nguyendat.myproject.entity.User;
import com.nguyendat.myproject.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    APIResponse<User> createUser(@RequestBody @Valid UserCreateRequest request){
        APIResponse apiResponse=new APIResponse();
        apiResponse.setResult(userService.createUser(request));
       return apiResponse;
    }

    @GetMapping
    List<User> getUsers(){
        return userService.getUsers();
    }

    @GetMapping("/{userId}")
    UserResponse getUser(@PathVariable("userId") String userId){
        return  userService.getUser(userId);
    }

    @PutMapping("/{userId}")
    UserResponse updateUser(@PathVariable String userId, @RequestBody UserUpdateRequest request){
        return userService.updateUser(userId,request);
    }
    @DeleteMapping("/{userId}")
    String deleteUser(@PathVariable String userId){
        userService.deleteUser(userId);
        return "User has been delete";
    }
}
