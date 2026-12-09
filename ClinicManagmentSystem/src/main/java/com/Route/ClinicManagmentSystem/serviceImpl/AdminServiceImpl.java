package com.Route.ClinicManagmentSystem.serviceImpl;

import com.Route.ClinicManagmentSystem.enums.Role;
import com.Route.ClinicManagmentSystem.model.User;
import com.Route.ClinicManagmentSystem.repository.UserRepository;
import com.Route.ClinicManagmentSystem.service.AdminService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminServiceImpl implements AdminService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createAdmin(User user) {
        user.setRole(Role.Admin);
        User user1 = userRepository.save(user);
        return user1;
    }

    @Override
    public User getAdmin(Long id) {
        User user = userRepository.getOne(id);
        if(user == null){
            System.out.println("helllooo");
        }
        return user;
    }
}
