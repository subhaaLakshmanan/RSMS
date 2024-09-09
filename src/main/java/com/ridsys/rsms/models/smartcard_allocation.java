package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="smartcard_allocation")
public class smartcard_allocation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String smartcard;
	@Column(name="box_id")
	private String boxid;
	@Column(name="operator_id")
	private int operatorid;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="created_date")
	private String 	createddate;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="updated_date")
	private String 	updateddate;
	private boolean isactive;
	private boolean isdelete;
	@Column(name="sub_id")
	private int subid;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="allocation_date")
	private String allocationdate;
	@Column(name="updated_by")
	private String updatedby;
	private String ip;
	@Column(name="is_allocated")
	private boolean isallocated;
	@Column(name="de_allocated")
	private boolean deallocated;
	@Column(name="is_defective")
	private boolean isdefective;
	private int castype;
	private int model;
	@Column(name="chip_id")
	private String chipid;
	@Column(name="due_amount")
	private double dueamount;
	@Column(name="total_amount")
	private double totalamount;
	@Column(name="is_emi")
	private boolean isemi;

	
}
