package com.yq.aicode.aop;

import com.yq.aicode.annotation.AuthCheck;
import com.yq.aicode.exception.BusinessException;
import com.yq.aicode.exception.ErrorCode;
import com.yq.aicode.model.User;
import com.yq.aicode.model.enums.UserRoleEnum;
import com.yq.aicode.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class AuthCheckInterceptor {

    @Autowired
    private UserService userService;

    @Around("@annotation(authCheck)")
    public Object doInterceptor(ProceedingJoinPoint joinPoint, AuthCheck authCheck) throws Throwable {
        // 获取方法需要的角色
        String mustRole = authCheck.mustRole();

        // 获取当前的登录用户
        RequestAttributes requestAttributes = RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
        User loginUser = userService.getLoginUser(request);

        UserRoleEnum enumByValue = UserRoleEnum.getEnumByValue(mustRole);

        // 不需要权限
        if (enumByValue == null) {
            return joinPoint.proceed();
        }

        UserRoleEnum loginUserRole = UserRoleEnum.getEnumByValue(loginUser.getUserRole());
        if (loginUserRole == null) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }

        // 管理员权限校验
        if (enumByValue == UserRoleEnum.ADMIN && loginUserRole != UserRoleEnum.ADMIN) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }
        return joinPoint.proceed();
    }

}
