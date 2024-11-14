package com.ridsys.rsms.request;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.models.SubscriberMst;

import lombok.Data;

@Data
public class UpdateLcoChangeRequest {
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
	private List<LcoChangeDTO> subscriberlist;
	@NotNull(message = "type is must")
	private int type;
	@NotNull(message = "retailerid is not null")
	private int retailerid;
}
