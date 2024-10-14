package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.PairHistoryDTO;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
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
	private int type;
	@Column(name = "sub_id")
	private int subid;
	@Column(name = "updated_date")
	private String updateddate;
	private boolean status;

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

	public PairHistory(String intendid, int subid,  int type,String updateddate,boolean status) {
		super();
		this.intendid = intendid;
		this.type = type;
		this.subid = subid;
		this.updateddate = updateddate;
		this.status=status;
	}

}
