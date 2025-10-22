package com.scalable.usermanagement.service;

import com.scalable.usermanagement.entity.BaseRequest;
import com.scalable.usermanagement.entity.BaseResponse;

public interface UserService {

    BaseResponse registerUser(BaseRequest request);

    BaseResponse loginUser(BaseRequest request);
}
