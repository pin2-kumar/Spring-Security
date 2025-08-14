package com.Security.entity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api.v1/admin/")

      //http://localhost:8080/api.v1/admin/welcome
public class Welcome {

	@GetMapping("/welcome")
	public String welcome() {
		return "WellCome";
	}
}
