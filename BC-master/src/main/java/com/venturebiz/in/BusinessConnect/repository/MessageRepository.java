package com.venturebiz.in.BusinessConnect.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venturebiz.in.BusinessConnect.controller.UserMessageController;
import com.venturebiz.in.BusinessConnect.dto.UserMessageDto;
import com.venturebiz.in.BusinessConnect.model.User;
import com.venturebiz.in.BusinessConnect.model.UserMessage;

public interface MessageRepository extends JpaRepository<UserMessage,Long> {

	

	

}
