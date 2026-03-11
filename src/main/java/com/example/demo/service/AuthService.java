package com.example.demo.service;
import com.example.demo.repository.UserRepository;
import com.example.demo.utilities.util;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    ///Verifica si existe el usuario(taxId) de existir verifica que las contraseñas descriptografadas coincidan
    public boolean login(String username, String password) {
        Optional<User> userOpt = userRepository.findByTaxId(username);
        if (userOpt.isEmpty()) return false;
        User user = userOpt.get();
        String pass = util.decrypt(user.getPassword());
        return pass.equals(password);
    }    
}
