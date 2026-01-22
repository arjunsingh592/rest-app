package com.example.restwithpostapi.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restwithpostapi.model.User;


@RestController 
@RequestMapping("/api")
public class DemoController {
	
	@GetMapping("/index")
	public String welcome() {
		return "welocme to restful APIs...!!!!";
	}
	
	@GetMapping("/data")
	public Map<List,String> dataJson(){
		Map<List,String> m = new HashMap<List, String>();
		m.put(List.of(123,456,789,901),"ids");
		m.put(List.of("aaaa","bbb","cccc"),"names");
		m.put(List.of("reczo"),"company");
		m.put(List.of(false),"Status");

		
		return m;
		
	}
	
	@PostMapping("/usr")
	public Object addUser(@RequestBody User u) {
		return  u;
	}

}
