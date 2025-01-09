package com.yash.ohsb.service;

import com.yash.ohsb.domain.User;
import java.util.List;

public interface AdminService {
    List<User> getAllBuyers();
    List<User> getAllSellers();
    void approveSeller(Long userId);
    void rejectSeller(Long userId);
}