package com.whnk.attendance;

import com.whnk.common.security.annotation.EnableCustomConfig;
import com.whnk.common.security.annotation.EnableRyFeignClients;
import com.whnk.common.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Sample模块
 *
 * @author
 */
@EnableCustomConfig
@EnableCustomSwagger2
@EnableRyFeignClients
@SpringBootApplication
public class AttendanceApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(AttendanceApplication.class, args);
        System.out.println("考勤模块启动成功");
    }
}
