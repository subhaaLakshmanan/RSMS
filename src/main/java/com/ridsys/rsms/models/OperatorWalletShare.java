package com.ridsys.rsms.models;

import java.math.BigDecimal;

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

import org.springframework.data.annotation.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "OperatorWalletShare.walletsharelistFromdateTodate", query = "select id,From_operatorId as fromopid,To_operatorId as toopid,amount,FR_OP_OB as fromopoldbalance,FR_OP_NB as fromopnewbalance,TO_OP_OB as toopoldbalance,TO_OP_NB as toopnewbalance,Log_Date as logdate from Operator_Wallet_Share where  (:operatorid = 0 OR From_operatorId = :operatorid) and date(Log_Date)>=:fromdate and date(Log_Date)<=:todate", resultSetMapping = "Mapping.walletshare")
@SqlResultSetMapping(name = "Mapping.walletshare", classes = {
		@ConstructorResult(targetClass = OperatorWalletShare.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "fromopid", type = Integer.class),
				@ColumnResult(name = "toopid", type = Integer.class),
				@ColumnResult(name = "amount", type = BigDecimal.class),
				@ColumnResult(name = "fromopoldbalance", type = BigDecimal.class),
				@ColumnResult(name = "fromopnewbalance", type = BigDecimal.class),
				@ColumnResult(name = "toopoldbalance", type = BigDecimal.class),
				@ColumnResult(name = "toopnewbalance", type = BigDecimal.class),
				@ColumnResult(name = "logdate", type = String.class)

		}) })
@Entity
@Data
@NoArgsConstructor
@Table(name = "Operator_Wallet_Share")
public class OperatorWalletShare {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="Id")
	private int id;
	@Column(name = "From_operatorId")
	private int fromopid=0;
	@Column(name = "To_operatorId")
	private int toopid=0;
	@Column(name="Amount")
	private BigDecimal amount = BigDecimal.ZERO;
	@Column(name = "FR_OP_OB")
	private BigDecimal fromopoldbalance = BigDecimal.ZERO;
	@Column(name = "FR_OP_NB")
	private BigDecimal fromopnewbalance = BigDecimal.ZERO;
	@Column(name = "TO_OP_OB")
	private BigDecimal toopoldbalance = BigDecimal.ZERO;
	@Column(name = "TO_OP_NB")
	private BigDecimal toopnewbalance = BigDecimal.ZERO;
	@Column(name="Remarks")
	private String Remarks;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "Log_Date")
	private String logdate;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "Updated_Date")
	private String updateddate;
	@Column(name="isupdate")
	private boolean isupdate=false;
	
	@Transient
	private String fromopname;
	@Transient
	private String toopname;
	

	public OperatorWalletShare(int id, int fromopid, int toopid, BigDecimal amount, BigDecimal fromopoldbalance,
			BigDecimal fromopnewbalance, BigDecimal toopoldbalance, BigDecimal toopnewbalance, String logdate) {
		super();
		this.id = id;
		this.fromopid = fromopid;
		this.toopid = toopid;
		this.amount = amount;
		this.fromopoldbalance = fromopoldbalance;
		this.fromopnewbalance = fromopnewbalance;
		this.toopoldbalance = toopoldbalance;
		this.toopnewbalance = toopnewbalance;
		this.logdate = logdate;
	}

	public OperatorWalletShare(int fromopid, int toopid, BigDecimal amount, BigDecimal fromopoldbalance,
			BigDecimal fromopnewbalance, BigDecimal toopoldbalance, BigDecimal toopnewbalance, String logdate,
			String updateddate, boolean isupdate, String Remarks) {
		super();

		this.fromopid = fromopid;
		this.toopid = toopid;
		this.amount = amount;
		this.fromopoldbalance = fromopoldbalance;
		this.fromopnewbalance = fromopnewbalance;
		this.toopoldbalance = toopoldbalance;
		this.toopnewbalance = toopnewbalance;
		this.logdate = logdate;
		this.updateddate = updateddate;
		this.isupdate = isupdate;
		this.Remarks = Remarks;
	}

}
