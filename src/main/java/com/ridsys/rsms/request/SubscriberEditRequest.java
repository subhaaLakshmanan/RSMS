package com.ridsys.rsms.request;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubscriberEditRequest {

	@NotNull(message = "customer is required")
	private String customername;
	@NotNull(message = "id is required")
	private Integer id;
	@NotEmpty(message = "customer last name is required")
	private String customerlastname;
	@NotEmpty(message = "date of birth is required")
	private String dateofbirth;
	@NotEmpty(message = "address is required")
	private String address;
//	@NotEmpty(message = "landline no is must")
	private String landlineno;
	@NotNull(message = "select islivetev")
	private Boolean islivetv;
//	@NotEmpty(message = "casform is is must")
	private String casformid;
	@NotEmpty(message = "father is must")
	private String fathername;
	@NotEmpty(message = "mobilno is must")
	private String mobileno;
	@NotEmpty(message = "install address is must")
	private String installaddress;
	private int dummyarea;
	private int customerno;
	@NotEmpty(message = "address proof is must")
	private String addressproof;
	@NotEmpty(message = "idproof is must")
	private String idproof;
	@NotNull(message = "address proof type id is must")
	private Integer addressprooftypeid;
	@NotNull(message = "id proof type id is must")
	private Integer idprooftypeid;
	@NotEmpty(message = "email is must")
	private String email;
	@NotEmpty(message = "role is must")
	private String role;
	@NotEmpty(message = "username is must")
	private String username;
	@NotNull(message = "select area id is must")
	private Integer areaid;
	@NotNull(message = "select street id is must")
	private Integer streetid;
	private boolean ishybrid=false;

}
