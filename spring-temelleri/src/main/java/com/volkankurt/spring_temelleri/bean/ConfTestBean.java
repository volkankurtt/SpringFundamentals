package com.volkankurt.spring_temelleri.bean;

import com.volkankurt.spring_temelleri.component.UserController;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(value = "bean100",proxyBeanMethods = true)
public class ConfTestBean {
    @Bean(value = "TestBean123") // beanlar configuration ile işaretlenmiş sınıflarda üretilir.
    // böylelikle üretilen beanlar tek bir yerde toplanır ve yönetimi daha kolay olur.
    public TestBean testBean() {
         TestBean testBean = new TestBean();
         testBean.setTitle("deneme");
         return testBean;
    }

    @Bean(value = "user-controller")
    public UserController userController(){
        return new UserController();
    }
}
