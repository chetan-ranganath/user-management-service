package com.scalable.usermanagement.service;

import com.scalable.usermanagement.entity.BaseRequest;

import com.scalable.usermanagement.entity.BaseResponse;
import com.scalable.usermanagement.entity.UserAccount;
import com.scalable.usermanagement.exception.BaseException;
import com.scalable.usermanagement.repository.UserRepository;
import com.scalable.usermanagement.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtUtil jwtUtil;

    @Override
    public BaseResponse registerUser(BaseRequest request) {
        try {
            UserAccount account = new UserAccount();
            account.setName(request.getUserName());
            account.setEmail(request.getEmail());
            account.setPhone(request.getPhone());
            account.setPassword(passwordEncoder.encode(request.getPassword()));
            userRepository.saveAndFlush(account);
            return new BaseResponse("201", "User Registered!", null);

        }
        catch (DataIntegrityViolationException e){
            e.printStackTrace();
            return new BaseResponse("400", "DataIntegrityViolationException : Email Already exists", null);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new BaseResponse("500", "Internal Server Error", null);
        }

    }

    @Override
    public BaseResponse loginUser(BaseRequest request) {
        try {
            Optional<UserAccount> accountDetails = userRepository.findByEmail(request.getEmail());
            if (accountDetails.isPresent()) {
                UserAccount account = accountDetails.get();
                if (passwordEncoder.matches(request.getPassword(), account.getPassword())) {
                    return new BaseResponse("200",
                            "Login Successful",
                            jwtUtil.generateJwtToken(request.getEmail(), request.getUserName()));
                } else {
                    throw new BaseException("401", "Invalid password");
                }
            } else {
                log.info("User not found for the transaction" + request.getTrackingHeader());
                throw new BaseException("404", "User not found!");
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return new BaseResponse("500", "Internal Server Error", null);
        }
    }
}
