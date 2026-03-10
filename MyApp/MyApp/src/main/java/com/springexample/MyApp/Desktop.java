package com.springexample.MyApp;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer {
	public void compile() {
		System.out.println("This is desktop speaking");
	}

}
