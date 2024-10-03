package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="retailer_recharge_log")
public class RetailerRechargeLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "lco_id", nullable = false)
    private int lcoid;
	@Column(name = "retailer_id", nullable = false)
    private int retailerid;
    private String smartcard;
    @Column(name = "old_balance")
    private double oldBalance;
    
    @Column(name = "product_id")
    private int productid;
    
    @Column(name = "productname")
    private String productname;
    
    @Column(name = "product_type")
    private int producttype;
    
    private int days;

    @Column(name = "customer_amt")
    private double customeramt;
    
    @Column(name = "cas_response")
    private String casresponse;
    @Column(name = "is_active")
    private boolean isactive;
    private String remarks;
    @Column(name = "transaction_remark")
    private String transactionremark;
    @Column(name = "transaction_type")
    private int transactiontype;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "expiry_date")
    private String expirydate;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "log_date")
    private String logdate;
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "update_date")
    private String updatedate;
    private int status;
    
    @Column(name = "box_id")
    private String boxid;
    @Column(name = "extra1")
    private String extra1;

    @Column(name = "tax")
    private double tax;

    @Column(name = "extra2")
    private String extra2;

    @Column(name = "mrp")
    private double mrp;
    
    @Column(name = "lco_commission")
    private double lcocommission;
   
    @Column(name = "lco_amount")
    private double lcoamount;
    
    @Column(name = "new_balance")
    private double newbalance;

    private int castype;

    @Column(name = "payment_mode")
    private int payment_mode;
    @Column(name = "transaction_group_type")
    private int transactiongrouptype;

    @Column(name = "is_refund")
    private boolean isrefund;

    @Column(name = "transaction_id", unique = true)
    private String transactionid;

}
