package com.example.Project.controller1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Controller1 {
@RequestMapping("/")
public String Default() {
	return "Login";
}

	
}
