package com.myapp.foodorder;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private AuthService authService;
    public AuthController(AuthService authService){
        this.authService=authService;
    }
    @PostMapping("/register")
    public String register(@RequestBody User user){
        return authService.register(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
        return authService.login(user);
    }

}
