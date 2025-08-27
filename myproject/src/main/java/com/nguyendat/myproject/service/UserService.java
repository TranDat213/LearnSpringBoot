package com.nguyendat.myproject.service;

import com.nguyendat.myproject.dto.request.UserCreateRequest;
import com.nguyendat.myproject.dto.request.UserUpdateRequest;
import com.nguyendat.myproject.dto.response.UserResponse;
import com.nguyendat.myproject.entity.User;
import com.nguyendat.myproject.exception.AppException;
import com.nguyendat.myproject.exception.ErrorCode;
import com.nguyendat.myproject.mapper.UserMapper;
import com.nguyendat.myproject.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class UserService {
    UserRepository userRepository;
    UserMapper userMapper;
    public User createUser(UserCreateRequest request){


        if(userRepository.existsByUserName(request.getUserName())){
           throw new AppException(ErrorCode.USER_EXISTED);
        }
        User user=userMapper.toUser(request);
        PasswordEncoder passwordEncoder=new BCryptPasswordEncoder(10);
        user.setPassWord(passwordEncoder.encode(request.getPassWord()));

        return  userRepository.save(user);
    }

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public UserResponse getUser(String userId){
        return userMapper.toUUserResponse(userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("user not found")));
    }

    public UserResponse updateUser(String userId, UserUpdateRequest request){
         User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));

        userMapper.userUpdate(user,request);

        return  userMapper.toUUserResponse(userRepository.save(user));
    }
    public void deleteUser(String userId){
        userRepository.deleteById(userId);
    }
}
