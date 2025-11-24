package com.venturebiz.in.BusinessConnect.dto;

import java.util.Date;

import com.venturebiz.in.BusinessConnect.model.User;

import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class UserMessageDto {

	
	private String message;
    private Long userId2;
}
