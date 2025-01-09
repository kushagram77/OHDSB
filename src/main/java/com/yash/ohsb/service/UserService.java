package com.yash.ohsb.service;

import com.yash.ohsb.domain.User;

import java.util.List;

public interface UserService {
    public User register(User user);
    public User login(String email,String password);
    public List<User> getUserList();
    public User update(User user);
    public void delete(Integer userId);
    public User findById(Integer id);
    public User findByUserName(String name);
    public void blockUser(Integer userId);
    public boolean isEmailExists(String email);

}
