package com.app.pft.service;

import com.app.pft.entity.Financer;
import com.app.pft.entity.User;
import com.app.pft.repository.FinancerRepository;
import com.app.pft.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private FinancerRepository financerRepository;

    public User signup(User user) {
        String password = user.getPassword();
        String encodedPassword = passwordEncoder.encode(password);
        user.setPassword(encodedPassword);
        return userRepository.save(user);
    }

    public Object getLoggedInUserDetails(String username) {
        User userToFind = userRepository.getByUsername(username);

        switch (userToFind.getRole())
        {
            case "FINANCER"->{
                Financer financer = financerRepository.getByUsername(username);
                return financer;
            }

            default -> {
                return null;
            }

        }
    }
}
