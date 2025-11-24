package com.venturebiz.in.BusinessConnect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.venturebiz.in.BusinessConnect.dto.ProfileUpdate;
import com.venturebiz.in.BusinessConnect.model.User;
import com.venturebiz.in.BusinessConnect.repository.UserRepository;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProfileController {
	
	@Autowired
	private UserRepository userRepository;
	
	    @PreAuthorize("hasAnyRole('USER','ADMIN')")
	    @GetMapping("/profile")
	    public ResponseEntity<?> getProfile(Authentication authentication) {

	        try {
	            String email = authentication.getName();

	            User user = userRepository.findByEmailAddress(email)
	                    .orElseThrow(() -> new RuntimeException("User Not Found"));

	            return ResponseEntity.ok(user);

	        } catch (Exception e) {
	            return ResponseEntity.badRequest().body(e.getMessage());
	        }
	    }
	    
	    @PreAuthorize("hasAnyRole('USER','ADMIN')")
	    @PutMapping("/profile/update")
	    public ResponseEntity<?> updateProfile (Authentication authentication, @RequestBody ProfileUpdate profileupdate) {
	    	try {
	    	String email=authentication.getName();
	    	User user= userRepository.findByEmailAddress(email)
	    			.orElseThrow(()->new RuntimeException("user not found"));
	    	
	    	user.setFullName(profileupdate.getFullName());
	    	user.setPhoneNumber(profileupdate.getPhoneNumber());
	    	user.setCompanyName(profileupdate.getCompanyName());
	    	user.setBusinessAddress(profileupdate.getBusinessAddress());
	    	user.setWebsiteUrl(profileupdate.getWebsiteUrl());
	    	user.setLinkedin(profileupdate.getLinkedin());
	    	// Add more fields you want to update

	    	userRepository.save(user);
	    	return ResponseEntity.ok("profile updated successfully");
	    }
	    	catch(Exception e) {
	    		 return ResponseEntity.badRequest().body(e.getMessage());
	    	}
	    }
	    	
	    	
	    	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	    	@DeleteMapping("/profile/delete")
	    	@Transactional
	    	public ResponseEntity<?> deleteProfile (Authentication authentication){
	    		try {
	    		String email=authentication.getName();
	    		
	    		userRepository.deleteByEmailAddress(email)
	    		
	    		
	    		.orElseThrow(()->new RuntimeException("User not found"));
	    		 
	    		 return ResponseEntity.ok("profile deleted successfully");
	    	}
	    		catch(Exception e) {
	    		 return ResponseEntity.badRequest().body(e.getMessage())	;
	    			}
	    	}
	    	
}


