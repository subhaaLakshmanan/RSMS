package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.ridsys.rsms.DTO.AreaChangeDTO;

import lombok.Data;

@Data
public class UpdateAreaChangeRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotNull(message = "operatorid is not null")
	private Integer operatorid;
	@NotNull(message = "areaid is must")
	private Integer areaid;
	@NotNull(message = "streetid is not null")
	private Integer streetid;
	@NotEmpty(message = "selectedsubscriberlist is not empty")
	private List<AreaChangeDTO> subscriberlist;

}
