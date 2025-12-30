package com.shree.airlines.service;

import com.shree.airlines.entity.Admin;
import com.shree.airlines.entity.User;

public interface LoginService {
    
    User loginUser(String email, String password);
    
    Admin loginAdmin(String email, String password);
    
    Object login(String email, String password);
}
