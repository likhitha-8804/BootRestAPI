package com.project4.BootRestAPI.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project4.BootRestAPI.Model.Public;
import com.project4.BootRestAPI.Service.PublicService;
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/public")
public class PublicController {
	@Autowired
	private PublicService pubserv;
	
	public PublicController(PublicService pubserv) {
		super();
		this.pubserv = pubserv;
	}
	//build create Public Rest API
	@PostMapping()
	public ResponseEntity<Public> savePublicEntity(@RequestBody Public pub) {
		
		return new ResponseEntity<Public>(pubserv.savePublic(pub),HttpStatus.CREATED);
		
		
	}
	@GetMapping("/getall")
	public List<Public> getAllPublic() {
		
		return pubserv.getAllPublic();
		
	}
	@GetMapping("get/{pid}")
	public ResponseEntity<Public> getPublicById(@PathVariable Long pid) {
	
		return new ResponseEntity<Public>(pubserv.getPublicById(pid),HttpStatus.OK);
		
	}
	@PutMapping("update/{pid}")
	public ResponseEntity<Public> updatePublicById(@PathVariable Long pid,@RequestBody Public pub) {
		return new ResponseEntity<Public>(pubserv.updatePublic(pub ,pid),HttpStatus.OK);
		
	}
	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deletePublic(@PathVariable Long id) {
		
		pubserv.deletePublic(id);
		return new ResponseEntity<String> ("Public deleted Successfully!.",HttpStatus.OK);
		
	}
	// Hello World
	public String greetHello() {
		return "Hello World";
	}
	
	
	
	

}
