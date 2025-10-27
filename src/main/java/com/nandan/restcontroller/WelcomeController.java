package com.nandan.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

	@Autowired
	private Environment env;

	@GetMapping("/greet")
	public String getWelcome() {

		String port = env.getProperty("server.port");

		return ":Good Eneving:(" + port + ")";

	}

}
