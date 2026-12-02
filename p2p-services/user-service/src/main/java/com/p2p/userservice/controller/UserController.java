package com.p2p.userservice.controller;

import org.springframework.web.bind.annotation.RestController;

import com.p2p.userservice.service.IUserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;
    
}
