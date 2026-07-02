package com.bindu.expensetracker.service;

import com.bindu.expensetracker.dto.RegisterRequest;
import com.bindu.expensetracker.entity.User;
import com.bindu.expensetracker.dto.LoginRequest;
import com.bindu.expensetracker.dto.LoginResponse;

public interface UserService {

    User registerUser(RegisterRequest request);
    LoginResponse loginUser(LoginRequest request);

}