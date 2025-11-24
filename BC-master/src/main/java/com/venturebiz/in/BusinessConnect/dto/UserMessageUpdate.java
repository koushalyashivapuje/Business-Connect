package com.venturebiz.in.BusinessConnect.dto;

import java.util.Date;

import com.venturebiz.in.BusinessConnect.model.User;

import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class UserMessageUpdate {
	private Long messageId;
	private String message;
	private Date dateTime;
	
	
	private Long userId1;
	
	private Long userId2;
}
