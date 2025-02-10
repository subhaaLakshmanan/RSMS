package com.ridsys.rsms.request;

import java.util.List;

import com.ridsys.rsms.DTO.RecurringSubscriberDTO;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BulkIsRecurringRequest {
	@NotNull(message = "recurringlist is must")
	private List<RecurringSubscriberDTO> recurringlist;
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "isrecurring is must")
	private Boolean isrecurring;
	

}
