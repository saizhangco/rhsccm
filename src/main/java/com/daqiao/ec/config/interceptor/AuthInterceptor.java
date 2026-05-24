package com.daqiao.ec.config.interceptor;

//import com.daqiao.ec.entity.User;
//import com.daqiao.ec.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Date;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private HttpSession httpSession;

//    @Autowired
//    private UserRepository userRepository;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        User user = (User) httpSession.getAttribute("user");
//        if (user == null) {
//            response.sendRedirect("/login");
//        } else {
//            // 判断是否 session 超时
//            user = userRepository.findByPhoneNumberAndPhonePrefix(user.getPhoneNumber(), user.getPhonePrefix());
//            long lastLoginTime = user.getLastLoginTime();
//            long currentTime = new Date().getTime();
//            return currentTime - lastLoginTime <= 30 * 60 * 1000;
//        }
        return true;
    }
}