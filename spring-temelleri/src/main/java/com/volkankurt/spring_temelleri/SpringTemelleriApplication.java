package com.volkankurt.spring_temelleri;



import ch.qos.logback.core.net.SyslogOutputStream;
import com.volkankurt.spring_temelleri.bean.TestBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringTemelleriApplication implements CommandLineRunner {

	@Autowired
	private ApplicationContext applicationContext;
	public static void main(String[] args) {

		SpringApplication.run(SpringTemelleriApplication.class, args);
	}
	@Override
	public void run(String... args) throws  Exception{
	  int beanDefinitionCount =	applicationContext.getBeanDefinitionCount();
		System.out.println("Bean Sayısı: " + beanDefinitionCount);

		String[] beanDefinitionNames = applicationContext.getBeanDefinitionNames();
		for (String beanDefinitionName : beanDefinitionNames) {
			System.out.println(beanDefinitionName);
		 }
		}
	@Bean(value = "testBean123") // beanlar configuration ile işaretlenmiş sınıflarda üretilir.
	// böylelikle üretilen beanlar tek bir yerde toplanır ve yönetimi daha kolay olur.
	public TestBean testBean(){
		return new TestBean();
	}

}
