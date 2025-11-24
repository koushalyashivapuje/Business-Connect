package com.venturebiz.in.BusinessConnect.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class UserMessage {
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long messageId;
	private String message;
	private Date dateTime;
	
	@ManyToOne
	private User userId1;
	@ManyToOne
	private User userId2;
}
