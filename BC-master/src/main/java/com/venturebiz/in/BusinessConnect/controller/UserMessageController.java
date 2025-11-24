package com.venturebiz.in.BusinessConnect.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.venturebiz.in.BusinessConnect.dto.UserMessageDto;
import com.venturebiz.in.BusinessConnect.dto.UserMessageUpdate;
import com.venturebiz.in.BusinessConnect.model.User;
import com.venturebiz.in.BusinessConnect.model.UserMessage;
import com.venturebiz.in.BusinessConnect.repository.MessageRepository;
import com.venturebiz.in.BusinessConnect.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserMessageController {
	
	@Autowired
	private MessageRepository messageRepository;
	@Autowired
	private UserRepository userRepository;
	
	
	 @PreAuthorize("hasAnyRole('USER','ADMIN')")
	@PostMapping("/message")
	public ResponseEntity<?> sendMessage(Authentication authentication,@RequestBody UserMessageDto userMessageDto){
		try {
			
		
		String email=authentication.getName();
     
        User sender = userRepository.findByEmailAddress(email)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        
        User receiver = userRepository.findById(userMessageDto.getUserId2())
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        UserMessage msg = new UserMessage();
        msg.setUserId1(sender);           
        msg.setUserId2(receiver);         
        msg.setMessage(userMessageDto.getMessage());
        msg.setDateTime(new Date());

        messageRepository.save(msg);

		
		return ResponseEntity.ok("Message send successfully");
		}
		catch(Exception ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
			
		}
	}	
	 
	 @PutMapping("message/update")
	public ResponseEntity<?> updateMessage(Authentication authentication,@RequestBody UserMessageUpdate updateUserMessage){
		
		try {
		
		UserMessage userMessage=messageRepository.findById(updateUserMessage.getMessageId())
				                .orElseThrow(()->new RuntimeException("Message not found"));
		
		User user1 = userRepository.findById(updateUserMessage.getUserId1())
				.orElseThrow(() -> new RuntimeException("User1 not found"));
		User user2 = userRepository.findById(updateUserMessage.getUserId2())
				.orElseThrow(() -> new RuntimeException("User1 not found"));
		
		userMessage.setUserId1(user1);
		userMessage.setUserId2(user2);
		userMessage.setMessage(updateUserMessage.getMessage());
		userMessage.setDateTime(updateUserMessage.getDateTime());
		
		messageRepository.save(userMessage);
		return ResponseEntity.ok("Message updated successfully");

		}
		catch(Exception ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
			
		}
		
	}
	 @DeleteMapping("message/delete/{id}")
	 public ResponseEntity<?> deleteMessage(Authentication authentication,@PathVariable long id){
		try { 
		messageRepository.deleteById(id);
		
		return ResponseEntity.ok("message deleted successfully");
		 
	 }
		catch(Exception ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		}
			
		}
	 
	 
	 
	 
}
