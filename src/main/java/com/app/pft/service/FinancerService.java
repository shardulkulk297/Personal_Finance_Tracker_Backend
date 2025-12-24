package com.app.pft.service;

import com.app.pft.entity.Financer;
import com.app.pft.entity.User;
import com.app.pft.repository.FinancerRepository;
import com.app.pft.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FinancerService {

    @Autowired
    private FinancerRepository financerRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    public Financer addFinancer(Financer financer) {
        User user = financer.getUser();
        user.setRole("FINANCER");
        user = userService.signup(user);
        financer.setUser(user);
        return financerRepository.save(financer);
    }
}
