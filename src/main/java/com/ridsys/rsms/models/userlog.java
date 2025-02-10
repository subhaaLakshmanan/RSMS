package com.ridsys.rsms.models;

import java.util.Set;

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

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "userlog.getUserlistId", query = "SELECT id,mobile_no as mobileno FROM user WHERE (:userid=0 or id=:userid)", resultSetMapping = "Mapping.userrecharge")
@SqlResultSetMapping(name = "Mapping.userrecharge", classes = {
		@ConstructorResult(targetClass = userlog.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "mobileno", type = String.class)

		}) })




@Entity
@Data
@NoArgsConstructor
@Table(name = "user")
public class userlog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "mobileno")
	private String mobileno;
	@Column(name = "android_id")
	private String androidid;
	@Column(name = "created_date")
	private String createddate;
	public userlog(int id, String mobileno) {
		super();
		this.id = id;
		this.mobileno = mobileno;
	}
	
}
