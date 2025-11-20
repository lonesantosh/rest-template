package com.nt.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.nt.model.Address;

@RestController
@RequestMapping("/std")
public class AddressConsumerController {

	@Autowired
	private RestTemplate temp;
	
	 @PostMapping("/add")
	public ResponseEntity<?> addAddress(@RequestBody Address address) {
		 
		 HttpHeaders header=new HttpHeaders();
		 header.setContentType(MediaType.APPLICATION_JSON);
		 
		 HttpEntity<Address> req=new HttpEntity<>(address,header);
		 
		String url="http://localhost:4041/home/save";
		ResponseEntity<?> res= temp.exchange(url, HttpMethod.POST, req, String.class);
		
		System.out.println("response header "+res.getBody());
		System.out.println("Response status code "+res.getStatusCode());
	    System.out.println("response status code value "+res.getStatusCodeValue());
		System.out.println("response header "+res.getHeaders());
		
		return new ResponseEntity<>(res.getBody(),HttpStatus.CREATED);
}
	 @GetMapping("/get/{id}")
	 public ResponseEntity<?> getAddessById(@PathVariable int id) {
		
		 String url = "http://localhost:4041/home/get/" + id;
		 ResponseEntity<?> res1= temp.exchange(url, HttpMethod.GET, null, String.class);
		 
		 return ResponseEntity.ok(res1.getBody());
	 }
	 
	 @GetMapping("/allData")
	 public ResponseEntity<?> getAllAddessData() {
		
		 String url = "http://localhost:4041/home/all" ;
		 ResponseEntity<?> res3= temp.exchange(url, HttpMethod.GET, null, String.class);
		 
		 return ResponseEntity.ok(res3.getBody());
	 }
}