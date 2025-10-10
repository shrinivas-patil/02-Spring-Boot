package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import in.ashokit.util.PwdUtils;

@SpringBootApplication
@ComponentScan(basePackages = { "in.ashokit", "com.ashokit"})
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = 
				SpringApplication.run(Application.class, args);
		System.out.println(run.getClass().getName());
	}
	
	@Bean
	public PwdUtils getInstance() {
		//Logics
		return new PwdUtils();
		
	}

}
