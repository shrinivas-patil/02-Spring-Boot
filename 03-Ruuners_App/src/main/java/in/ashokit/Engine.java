package in.ashokit;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Engine {
	
	public Engine() {
		System.out.println("Engine :: Constructor");
	}
	
	@PostConstruct
	public void m1() {
		System.out.println("this is init( ) method");
	}
	
	@PreDestroy
	public void m2() {
		System.out.println("this is destroy( ) method");
	}

}
