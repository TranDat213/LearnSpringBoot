package com.video2.identity.service;

import com.video2.identity.dto.request.UserCreationRequest;
import com.video2.identity.dto.request.UserUpdateRequest;
import com.video2.identity.dto.response.UserResponse;
import com.video2.identity.entity.User;
import com.video2.identity.exception.AppException;
import com.video2.identity.exception.ErrorCode;
import com.video2.identity.mapper.UserMapper;
import com.video2.identity.reponsitory.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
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

    public User createUser(UserCreationRequest request){


        if(userRepository.existsByUserName(request.getUserName()))
            throw new AppException(ErrorCode.USER_EXISTED);
        User user= userMapper.toUser(request);

        PasswordEncoder passwordEncoder= new BCryptPasswordEncoder(10);
        user.setPassWord(passwordEncoder.encode(request.getPassWord()));

        return userRepository.save(user);

    }
    public List<User> getUsers(){
        return userRepository.findAll();
    }
    public UserResponse getUser(String id){
        return userMapper.toUserresponse( userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User Not Found")));
    }
    public UserResponse updateUser(String userId, UserUpdateRequest request){
        User user=userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("User Not Found"));

      userMapper.updateUser(user,request);

        return userMapper.toUserresponse( userRepository.save(user));
    }

    public void deleteUser(String userId){
        userRepository.deleteById(userId);
    }
}
