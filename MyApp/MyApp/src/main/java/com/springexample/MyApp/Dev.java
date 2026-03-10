package com.springexample.MyApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {
	@Autowired
	//@Qualifier("laptop")
	private Computer comp;
	//@Autowired // field injections
	//private Laptop lap;
	
	//alternative-->constructor injection
//	public Dev(Laptop lap) {
//		this.lap=lap;
//	}
	
	public  void build() {
		comp.compile();
		System.out.println("Hello i am in!!");
	}

}
