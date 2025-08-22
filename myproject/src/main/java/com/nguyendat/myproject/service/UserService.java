package com.nguyendat.myproject.service;

import com.nguyendat.myproject.dto.request.UserCreateRequest;
import com.nguyendat.myproject.dto.request.UserUpdateRequest;
import com.nguyendat.myproject.entity.User;
import com.nguyendat.myproject.exception.AppException;
import com.nguyendat.myproject.exception.ErrorCode;
import com.nguyendat.myproject.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class UserService {
    UserRepository userRepository;

    public User createUser(UserCreateRequest request){
        User user=new User();

        if(userRepository.existsByUserName(request.getUserName())){
           throw new AppException(ErrorCode.USER_EXISTED);
        }
        user.setUserName(request.getUserName());
        user.setPassWord(request.getPassWord());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDob(request.getDob());

        return  userRepository.save(user);
    }

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public User getUser(String userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("user not found"));
    }

    public User updateUser(String userId, UserUpdateRequest request){
         User user = getUser(userId);

        user.setPassWord(request.getPassWord());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDob(request.getDob());

        return  userRepository.save(user);
    }
    public void deleteUser(String userId){
        userRepository.deleteById(userId);
    }
}
