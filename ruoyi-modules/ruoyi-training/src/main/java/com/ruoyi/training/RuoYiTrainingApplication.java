package com.ruoyi.training;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

/**
 * 训练管理模块
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
public class RuoYiTrainingApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RuoYiTrainingApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  训练管理模块启动成功   ლ(´ڡ`ლ)ﾞ");
    }
}
