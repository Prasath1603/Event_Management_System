package com.example.event.User;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public Boolean addUser(User user){
        if(checkUser(user)){
            return false;
        }

        userRepository.save(user);
        System.out.println(user.toString());
        return true;
    }

    public Boolean checkUser(User user){
        String email = user.getEmail();
        String password = user.getPassword();
        User found = userRepository.findById(email).orElse(null);

        if(found != null){
            return found.getPassword().equals(password);
        }
        else{
            return false;
        }
    }

    public Boolean isAdmin(User user){
        User found = userRepository.findById(user.getEmail()).orElse(null);
        if(found != null){
            return found.getAdmin();
        }
        else{ return false;}
    }
}
