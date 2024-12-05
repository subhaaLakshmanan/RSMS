package com.ridsys.rsms.request;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class MessageRequest {
	@NotBlank(message = "role is must")
	private String role;
	@NotBlank(message = "username is must")
	private String username;
	@NotBlank(message = "msgcontent is must")
	private String msgcontent;
	@NotBlank(message = "intendto is must")
	private String intendto;
	private String sentdate;
	private String uid;
	@NotNull(message = "forcemsg is not null")
	private Boolean forcemsg = false;
	@NotNull(message = "delete message is not null")
	private Boolean deletemsg = false;
	@NotBlank(message = "intendid is must")
	private String intendid;
	@NotNull(message = "scrollmessage  is not null")
	private Boolean scrollmsg = false;
//	@NotNull(message = "languagetype is must")
	private String languagetype;
	@NotNull(message = "castype is must")
	private Integer castype;
	private String fontcolor;
	private String bgcolor;
	@NotBlank(message = "repeatfor is must")
	private String repeatfor;
	@NotBlank(message = "duration is must")
	private String duration;
	@NotBlank(message = "timegap is must")
	private String timegap;
	private String deletedate;
	@NotNull(message = "isresend  is not null")
	private Boolean isresend = false;
	private String transparency;
	private String position;
	@NotBlank(message = "fontsize is not null")
	private String fontsize;
	@NotNull(message = "service  is not null")
	private Integer serviceid = 0;

}
