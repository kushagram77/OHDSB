package com.yash.ohsb.serviceimpl;

import com.yash.ohsb.domain.User;
import com.yash.ohsb.enums.UserRole;
import com.yash.ohsb.repository.UserRepository;
import com.yash.ohsb.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    //If an exception occurs within the transactional method, Spring automatically rolls back the transaction, preventing partial updates and maintaining data integrity.
    //If the method executes successfully, Spring commits the transaction, persisting the changes to the database.

//    @Autowired
//    private PasswordEncoder passwordEncoder;
    @Transactional
    public User register(User user){

        //user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User login(String email,String password){
        return userRepository.findByNameAndPassword(email, password).orElse(null);
    }

    public List<User> getUserList(){
        return  userRepository.findAll();
    }
    @Transactional
    public User update(User user){
        return userRepository.save(user);
    }

    @Transactional
    public void delete(Integer userId){
        userRepository.deleteById(Long.valueOf(userId));
    }

    public User findById(Integer id){
        return  userRepository.findById(Long.valueOf(id)).orElse(null);
    }

    public boolean isEmailExists(String email){
        User user=userRepository.findByEmail(email).orElse(null);
        if(user!=null)return true;
        else return false;
    }

    public User findByUserName(String name){
        return  userRepository.findByName(name).orElse(null);
    }

    @Transactional
    public void blockUser(Integer userId){
        Optional<User> optionaluser=userRepository.findById(Long.valueOf(userId));
        optionaluser.ifPresent(user->{
            user.setRole(UserRole.REQUESTEDSELLER);
            userRepository.save(user);
        });

    }

}
