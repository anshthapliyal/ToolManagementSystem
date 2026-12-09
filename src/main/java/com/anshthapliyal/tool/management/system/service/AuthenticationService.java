package com.anshthapliyal.tool.management.system.service;

import com.anshthapliyal.tool.management.system.dto.auth.JwtResponse;

public interface AuthenticationService {
    public JwtResponse doAuthenticate(String email, String password);

}
