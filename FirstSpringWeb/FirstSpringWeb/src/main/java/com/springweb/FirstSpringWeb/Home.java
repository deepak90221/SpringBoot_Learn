package com.springweb.FirstSpringWeb;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
//@Controller

@RestController
public class Home {
	@RequestMapping("/")
	@ResponseBody
	public String greet() {
		return "Welcome home!!";
	}
	
	@RequestMapping("/about")
	public String about() {
		return "About what??";
	}

}
