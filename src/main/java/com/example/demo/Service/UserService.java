package com.example.demo.Service;


import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;


    public User registeruser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public List<User> getallusers(){
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    public String delete(Long id){
        if (!userRepository.existsById(id)) {
            return "User not found!";
        }
        userRepository.deleteById(id);
        return "User deleted successfully!";
    }





//    public String deleteUser(Long id) {
//        userRepository.deleteById(id);
//        return "user delete successfully";
//    }


//    public void saveuser(User user) {
//        userRepository.save(user);
//    }





}
