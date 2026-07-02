package com.bindu.expensetracker.service;

import com.bindu.expensetracker.dto.RegisterRequest;
import com.bindu.expensetracker.entity.User;

public interface UserService {

    User registerUser(RegisterRequest request);

}