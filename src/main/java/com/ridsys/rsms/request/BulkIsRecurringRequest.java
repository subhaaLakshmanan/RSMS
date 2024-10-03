package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.RecurringSubscriberDTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BulkIsRecurringRequest {
	@NotNull(message = "recurringlist is must")
	private List<RecurringSubscriberDTO> recurringlist;
	@NotNull(message = "role is must")
	private String role;
	@NotNull(message = "username is must")
	private String username;
	

}
