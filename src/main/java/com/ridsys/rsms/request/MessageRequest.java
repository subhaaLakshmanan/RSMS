package com.ridsys.rsms.request;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class MessageRequest {

	private String role;
	private String username;
	private String msgcontent;
	private String intendto;
	private String sentdate;
	private String uid;
	private boolean forcemsg;
	private boolean deletemsg;
	private String intendid;
	private boolean scrollmsg;
    private String languagetype;
	private int castype;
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
