package com.video1.practice1_string_boot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PracticeStringBoot {
    @GetMapping("/practice1")
    String sayMyName(){
        return "King of coder: Trần Nguyễn Đạt";
    }
}
