package com.nguyendat.myproject.dto.request;

import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreateRequest {
    @Size(min=3,message = "USERNAME_INVALID")
    String userName;
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$"
            ,message = "PASSWORD_INVALID")
    String passWord;
    String firstName;
    String lastName;
    @Past(message = "DOB_INVALID")
    LocalDate dob;
}
