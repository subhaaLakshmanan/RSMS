package com.ridsys.rsms.models;

import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;

/*import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
*/
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "broadcaster_master",uniqueConstraints = {@UniqueConstraint(columnNames = "broadcaster_name")})
public class Broadcaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotNull
	@Column(name="broadcaster_name")
	private String broadcastername;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="created_date")
	private String createddate;
	@Column(name="isactive")
	private boolean isactive;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="updated_date")
	private String updateddate;
	@Column(name="mso_id")
	private int msoid;
	@Transient
	private String role;
	@Transient
	private String username;
	@Transient
	private List<Broadcaster> idlist;
	public Broadcaster(String broadcastername,  boolean isactive,String createddate) {
		super();
		this.broadcastername = broadcastername;
		this.createddate = createddate;
		this.isactive = isactive;
	}
	public Broadcaster(String broadcastername, String updateddate,int id,boolean isactive) {
		super();
		this.id = id;
		this.broadcastername = broadcastername;
		this.updateddate = updateddate;
		this.isactive=isactive;
	}
	public Broadcaster(int id, boolean isactive, String updateddate) {
		super();
		this.id = id;
		this.isactive = isactive;
		this.updateddate = updateddate;
	}
	public Broadcaster(  String broadcastername,boolean isactive,int id, String updateddate) {
		super();
		this.id = id;
		this.broadcastername = broadcastername;
		this.isactive = isactive;
		this.updateddate = updateddate;
	}
	
	
}
