package com.jforce.hr.service;

import com.jforce.hr.dto.LoginDto;
import com.jforce.hr.dto.RegisterDto;

public interface AuthService {
    String register(RegisterDto registerDto);

    String login(LoginDto loginDto);
}
