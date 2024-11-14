package com.ridsys.rsms.request;

import javax.persistence.Column;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class MessageRequest {
@NotEmpty(message = "role is must")
	private String role;
@NotEmpty(message = "username is must")
	private String username;
@NotEmpty(message = "msgcontent is must")
	private String msgcontent;
@NotEmpty(message = "intendto is must")
	private String intendto;
	private String sentdate;
	private String uid;
	private boolean forcemsg;
	private boolean deletemsg;
	@NotEmpty(message = "intendid is must")
	private String intendid;
	private boolean scrollmsg;
    private String languagetype;
    @NotNull(message = "castype is must")
	private Integer castype;
	private String fontcolor;
	private String bgcolor;
	private String repeatfor;
	private String duration;
	private String timegap;
	private String deletedate;
	private boolean isresend;
	private String transparency;
	private String position;
	private String fontsize;
	private int serviceid;
	
}
