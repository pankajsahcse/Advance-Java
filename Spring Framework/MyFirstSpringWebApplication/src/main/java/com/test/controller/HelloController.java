package com.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {

	@GetMapping("/")
//	@RequestMapping(value = "/", method = RequestMethod.GET)
	public ModelAndView sayHello() {
		return new ModelAndView("hello", "msg", "Hey Hello I am Hello Controll sayHello Method");
	}
	
	@GetMapping("/test")
	public String test() {
		return "test";  // test.jsp page pe return hoga
	}
	
	@GetMapping("/model")
	public String method2(Model model) {
		model.addAttribute("msg1","This is first Message");
		model.addAttribute("msg2", "This is second Message");
		
		return "test2"; // test2.jsp file pe data milegi
	}
	
}
