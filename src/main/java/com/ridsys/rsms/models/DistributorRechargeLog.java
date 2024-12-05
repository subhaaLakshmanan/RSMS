package com.ridsys.rsms.models;

import java.math.BigDecimal;

import javax.annotation.Generated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="distributorrechargelog")
public class DistributorRechargeLog {
	
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(name = "operatorid", nullable = false)
	    private Integer operatorId=0;

	    @Column(name = "distributorid", nullable = false)
	    private Integer distributorId=0;

	    @Column(name = "oldbalance", precision = 10, scale = 2)
	    private BigDecimal oldBalance = BigDecimal.ZERO;

	    @Column(name = "amount", precision = 10, scale = 2)
	    private BigDecimal amount = BigDecimal.ZERO;

	    @Column(name = "transactiongrouptype")
	    private Integer transactionGroupType=0;

	    @Column(name = "expirydate")
	    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	    private String expiryDate;

	    @Column(name = "logdate", nullable = false, updatable = false)
	    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	    private String logDate;

	    @Column(name = "remarks", length = 255)
	    private String remarks;

	    @Column(name = "transactionremarks", length = 255)
	    private String transactionRemarks;

	    @Column(name = "currentbalance", precision = 10, scale = 2)
	    private BigDecimal currentBalance = BigDecimal.ZERO;

	    @Column(name = "isrefund", columnDefinition = "tinyint(1) default 0")
	    private Boolean isRefund = false;

	    @Column(name = "packageid")
	    private Integer packageId=0;

	    @Column(name = "days")
	    private Integer days = 0;

	    @Column(name = "customeramount", precision = 10, scale = 2)
	    private BigDecimal customerAmount = BigDecimal.ZERO;

	    @Column(name = "commission", precision = 10, scale = 2)
	    private BigDecimal commission = BigDecimal.ZERO;

	    @Column(name = "castype")
	    private Integer caType = 0;

	    @Column(name = "mrp", precision = 10, scale = 2)
	    private BigDecimal mrp = BigDecimal.ZERO;

	    @Column(name = "groupid")
	    private Integer groupId = 1;

	    @Column(name = "smartcard", length = 55)
	    private String smartCard;

	    @Column(name = "boxid", length = 55)
	    private String boxId;

}
