package com.example.event.User;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public Boolean signup(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PostMapping("/login")
    public Boolean login(@RequestBody User user) {
        return userService.checkUser(user);
    }

    @PostMapping("/isAdmin")
    public Boolean isAdmin(@RequestBody User user) {
        return userService.isAdmin(user);
    }
}
