package com.ridsys.rsms.models;

import java.util.List;

/*import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
*/
import com.fasterxml.jackson.annotation.JsonFormat;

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
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Broadcaster.getallactivelist", query = "select id,broadcaster_name,isactive,if(isactive,'Active','Deactive') as statusdisplay,if(mso_id is null,0,mso_id) as mso_id,created_date,updated_date from broadcaster_master where isactive=true order by id desc", resultSetMapping = "Mapping.GetBroadcasterList")
@NamedNativeQuery(name = "Broadcaster.getall", query = "select id,broadcaster_name,isactive,if(isactive,'Active','Deactive') as statusdisplay,if(mso_id is null,0,mso_id) as mso_id,created_date,updated_date from broadcaster_master order by id desc", resultSetMapping = "Mapping.GetBroadcasterList")
@SqlResultSetMapping(name = "Mapping.GetBroadcasterList", classes = {
		@ConstructorResult(targetClass = Broadcaster.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "broadcaster_name", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "mso_id", type = Integer.class),
				@ColumnResult(name = "created_date", type = String.class),
				@ColumnResult(name = "updated_date", type = String.class)

		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "broadcaster_master", uniqueConstraints = { @UniqueConstraint(columnNames = "broadcaster_name") })
public class Broadcaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank(message = "broadcaster name is must")
	@Column(name = "broadcaster_name")
	private String broadcastername;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "isactive")
	private boolean isactive = true;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "mso_id")
	private int msoid = 0;
	@Transient
	private String role;
	@Transient
	private String username;
	@Transient
	private List<Broadcaster> idlist;
	@Transient
	private String statusdisplay;

	public Broadcaster(String broadcastername, boolean isactive, String createddate) {
		super();
		this.broadcastername = broadcastername;
		this.createddate = createddate;
		this.isactive = isactive;
	}

	public Broadcaster(String broadcastername, String updateddate, int id, boolean isactive) {
		super();
		this.id = id;
		this.broadcastername = broadcastername;
		this.updateddate = updateddate;
		this.isactive = isactive;
	}

	public Broadcaster(int id, boolean isactive, String updateddate) {
		super();
		this.id = id;
		this.isactive = isactive;
		this.updateddate = updateddate;
	}

	public Broadcaster(String broadcastername, boolean isactive, int id, String updateddate) {
		super();
		this.id = id;
		this.broadcastername = broadcastername;
		this.isactive = isactive;
		this.updateddate = updateddate;
	}

	public Broadcaster(int id, String broadcastername, boolean isactive, String statusdisplay, int msoid,
			String createddate, String updateddate) {
		super();
		this.id = id;
		this.broadcastername = broadcastername;
		this.createddate = createddate;
		this.isactive = isactive;
		this.updateddate = updateddate;
		this.msoid = msoid;
		this.statusdisplay = statusdisplay;
	}

}
