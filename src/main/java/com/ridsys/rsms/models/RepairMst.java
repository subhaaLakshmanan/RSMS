package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="repair_mst")
public class RepairMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Lob
	@Column(name="supplier_id")
	private Long supplierid;
	@Column(name="repair_date")
	private String repairdate;
	private String remarks;
	@Lob
	@Column(name="item_id")
	private Long itemid;
	private int quantity;
	private double price;
	private double discount;
	@Column(name="total_amount")
	private double totalamount;
	@Column(name="box_id")
	private String boxid;
	private boolean isactive;
	@Column(name="updated_date")
	private String updateddate;
	@Column(name="operator_id")
	private int operatorid;
	
	
	
	
	

}
