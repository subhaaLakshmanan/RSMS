package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.PairHistoryDTO;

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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "PairHistory.getSmartcardList", query = "select intend_id as intendid from pair_history where type=1 and status=1", resultSetMapping = "Mapping.Getsmartcardlist")
@NamedNativeQuery(name = "PairHistory.getBoxidList", query = "select intend_id as intendid from pair_history where type=2 and status=1", resultSetMapping = "Mapping.Getsmartcardlist")
@SqlResultSetMapping(name = "Mapping.Getsmartcardlist", classes = {
		@ConstructorResult(targetClass = PairHistoryDTO.class, columns = {
				@ColumnResult(name = "intendid", type = String.class) })

})

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pair_history")
public class PairHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "intend_id")
	private String intendid;
	private int type = 0;
	@Column(name = "sub_id")
	private int subid = 0;
	@Column(name = "updated_date")
	private String updateddate;
	private boolean status = false;

	public PairHistory(String intendid, int type, String updateddate, boolean status) {
		super();
		this.intendid = intendid;
		this.type = type;
		this.updateddate = updateddate;
		this.status = status;
	}

	public PairHistory(String intendid) {
		super();
		this.intendid = intendid;
	}

	public PairHistory(String intendid, int subid, int type, String updateddate, boolean status) {
		super();
		this.intendid = intendid;
		this.type = type;
		this.subid = subid;
		this.updateddate = updateddate;
		this.status = status;
	}

}
