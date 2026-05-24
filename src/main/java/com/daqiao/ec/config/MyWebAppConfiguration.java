/**
 * Copyright (C) Alibaba Cloud Computing
 * All rights reserved.
 * <p>
 * 版权所有 (C) 阿里云计算有限公司
 */
package com.daqiao.ec.config;

import com.daqiao.ec.config.interceptor.AuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @Author : huailai
 * @Date : 2022/09/10
 * @Time : 08:46
 * @Description: TODO
 */
@Configuration
public class MyWebAppConfiguration implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor).addPathPatterns("/**")
                .excludePathPatterns(
                        "/login",
                        "/enroll",
                        "/password",
                        "/passwordCodeCheck/**",
                        "/sendMessageCodeCheck/**",
                        "/sendMessageCode/**",
                        "/static/**",
                        "/checkHealth",
                        "/jump",
                        "/medicine");
    }
}
