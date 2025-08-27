package com.video2.identity.controller;

import com.video2.identity.dto.request.APIResponse;
import com.video2.identity.dto.request.AutherticationRequest;
import com.video2.identity.dto.response.AuthericationRespone;
import com.video2.identity.service.AuthericationService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthericationController {
    AuthericationService authericationService;

    @PostMapping("/log-in")
    APIResponse<AuthericationRespone> authenticate(@RequestBody AutherticationRequest request){
        boolean result=authericationService.authericate(request);
        return APIResponse.<AuthericationRespone>builder()
                .result(AuthericationRespone.builder()
                        .authericate(result)
                        .build())
                .build();

    }
}
