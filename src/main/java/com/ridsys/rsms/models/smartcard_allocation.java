package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "smartcard_allocation")
public class smartcard_allocation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String smartcard;
	@Column(name = "box_id")
	private String boxid;
	@Column(name = "operator_id")
	private int operatorid = 0;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	private boolean isactive = true;
	private boolean isdelete = false;
	@Column(name = "sub_id")
	private int subid = 0;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "allocation_date")
	private String allocationdate;
	@Column(name = "updated_by")
	private String updatedby;
	private String ip;
	@Column(name = "is_allocated")
	private boolean isallocated = false;
	@Column(name = "de_allocated")
	private boolean deallocated = false;
	@Column(name = "is_defective")
	private boolean isdefective = false;
	private int castype = 0;
	private int model = 0;
	@Column(name = "chip_id")
	private String chipid;
	@Column(name = "due_amount")
	private double dueamount = 0.00;
	@Column(name = "total_amount")
	private double totalamount = 0.00;
	@Column(name = "is_emi")
	private boolean isemi = false;

}
