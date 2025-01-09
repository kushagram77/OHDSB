package com.yash.ohsb.serviceimpl;



import com.yash.ohsb.domain.User;
import com.yash.ohsb.repository.UserRepository;
import com.yash.ohsb.enums.UserRole;
import com.yash.ohsb.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> getAllBuyers() {
        return userRepository.findByRole(UserRole.BUYER);
    }

    @Override
    public List<User> getAllSellers() {
        List<User> u1=new ArrayList<>();
        u1=userRepository.findByRole(UserRole.SELLER);
        List<User> u2=new ArrayList<>();
        u2=userRepository.findByRole(UserRole.REQUESTEDSELLER);
        List<User> u3=new ArrayList<>();

        u3.addAll(u1);
        u3.addAll(u2);
        return u3;

    }

    @Override
    public void approveSeller(Long userId) {
        userRepository.findById(userId).ifPresent(seller -> {
            seller.setRole(UserRole.SELLER);
            userRepository.save(seller);
        });
    }

    @Override
    public void rejectSeller(Long userId) {
        userRepository.deleteById(userId);
    }
}
