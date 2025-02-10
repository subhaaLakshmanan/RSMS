package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.ForceTuningDTO;
import com.ridsys.rsms.DTO.ScrollHistoryReportDTO;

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
import javax.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "ForceTuning.getAllForceTuningData", query = "SELECT CASE WHEN ft.intend_to = 'lco' then (SELECT op.operator_name FROM operator op WHERE op.operator_id = ft.intend_id LIMIT 1) when ft.intend_to='mso' then 'MSO' ELSE  ft.intend_to END AS intendiddisplay,ft.intend_to as intendto,ft.log_date as logdate,'Active' AS status,cm.cas_name as casname FROM force_tuning ft JOIN cas_master cm ON cm.id = ft.castype ORDER BY ft.id DESC LIMIT 200", resultSetMapping = "Mapping.GetForceTuningData")
@SqlResultSetMapping(name = "Mapping.GetForceTuningData", classes = {
		@ConstructorResult(targetClass = ForceTuningDTO.class, columns = {
				@ColumnResult(name = "intendiddisplay", type = String.class),
				@ColumnResult(name = "intendto", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "casname", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "force_tuning")
public class ForceTuning {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank(message = "intendid is must")
	@Column(name = "intend_id")
	private String intendid;
	@Column(name = "intend_to")
	@NotBlank(message = "intendto is must")
	private String intendto;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "log_date")
	private String logdate;
	@Column(name = "tuning_status")
	private boolean tuningstatus = false;
	private int castype = 0;
	@Transient
	private String role;
	@Transient
	private String username;

	public ForceTuning(String intendid, String intendto, boolean tuningstatus, String logdate, int castype) {
		super();
		this.intendid = intendid;
		this.intendto = intendto;
		this.logdate = logdate;
		this.tuningstatus = tuningstatus;
		this.castype = castype;
	}

}
