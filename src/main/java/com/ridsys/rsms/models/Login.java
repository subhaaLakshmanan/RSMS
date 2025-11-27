package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.SmartcardAllocationDTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Login.getLoginByRole", query = "select date_format(expiry_date,'%d %M %Y') as expiryDate,DATEDIFF(expiry_date,NOW()) as remainingdays from login where role=:role", resultSetMapping = "Mapping.GetLoginDetails")
@SqlResultSetMapping(name = "Mapping.GetLoginDetails", classes = {
		@ConstructorResult(targetClass = Login.class, columns = {
				@ColumnResult(name = "expiryDate", type = String.class),
				@ColumnResult(name = "remainingdays", type = Integer.class),

		}) })


@Entity
@Data
@NoArgsConstructor
@Table(name="login")
public class Login {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    @Column(name = "username", nullable = false, length = 100)
	    private String username;

	    @Column(name = "password", nullable = false, length = 100)
	    private String password;

	    @Column(name = "role", nullable = false, length = 100)
	    private String role;

	    @Column(name = "expiry_date")
	    @JsonFormat(pattern = "yyyy-MM-dd hh:mm:ss")
	    private String expiryDate;

	    @Column(name = "valid")
	    private Boolean valid=false;

	    @Column(name = "created_date")
	    @JsonFormat(pattern = "yyyy-MM-dd hh:mm:ss")
	    private String createdDate;
	    
	    @Column(name="permission",columnDefinition = "text")
	    private String permission;
	    
	    @Transient 
	    private int remainingdays;
	    
	 

		public Login(String expiryDate, int remainingdays) {
			super();
			this.expiryDate = expiryDate;
			this.remainingdays = remainingdays;
		}

		public Login(String username, String password, String role, String expiryDate, Boolean valid,
				String createdDate) {
			super();
			this.username = username;
			this.password = password;
			this.role = role;
			this.expiryDate = expiryDate;
			this.valid = valid;
			this.createdDate = createdDate;
		}
	    
	    
	    
}
