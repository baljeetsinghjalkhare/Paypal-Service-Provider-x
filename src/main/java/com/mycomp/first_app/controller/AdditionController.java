package com.mycomp.first_app.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycomp.first_app.model.AddRequest;
@RestController
@RequestMapping("/api")
public class AdditionController {
	@PostMapping("/add")
public int addNumbers(@RequestBody AddRequest request)
{
	int sum=request.getVal1()+request.getVal2();
	return sum;
}
  y 
}