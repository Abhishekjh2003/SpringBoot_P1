package com.example.SpringBoot_P1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
	
	@GetMapping("/test1")
	public String Save()
	{
		return "Hellopppp";
	}
	
	
	@PostMapping("/insert")
	public String read()
	{
		return "Hey Everyone" ;
	}

}
