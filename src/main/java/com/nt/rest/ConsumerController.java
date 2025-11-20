package com.nt.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/app")
public class ConsumerController //implements CommandLineRunner
{

	@Autowired
	private RestTemplate temp;

	@GetMapping("/get")
	public ResponseEntity<String> getData(@RequestBody String msg) {
		String url="http://localhost:4041/home/all";
		ResponseEntity<String> res=temp.exchange(url,HttpMethod.GET,
			null,String.class);
		System.out.println("response header "+res.getBody());
		System.out.println("Response status code "+res.getStatusCode());
		System.out.println("response status code value "+res.getStatusCodeValue());
		System.out.println("response header "+res.getHeaders());
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	
	@PostMapping("/add")
	public ResponseEntity<String> addData(@RequestBody String msg) {
		
		//String url="http://localhost:4041/home/all";
		String url="http://localhost:4041/home/send";
		ResponseEntity<String> res=temp.exchange(url,HttpMethod.POST,null,String.class);
		System.out.println("response header "+res.getBody());
		System.out.println("Response status code "+res.getStatusCode());
	System.out.println("response status code value "+res.getStatusCodeValue());
		System.out.println("response header "+res.getHeaders());
		
		 return new ResponseEntity<String>("hello"+msg,HttpStatus.OK);
	}
}
