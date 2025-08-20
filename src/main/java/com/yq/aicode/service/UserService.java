package com.yq.aicode.service;

import com.mybatisflex.core.service.IService;
import com.yq.aicode.model.User;
import com.yq.aicode.model.dto.UserRegisterRequest;

/**
 * 用户 服务层。
 *
 * @author liyongqing
 */
public interface UserService extends IService<User> {

    Long userRegist(UserRegisterRequest userRegisterRequest);

    String getEncryptPassword(String userPassword);
}
