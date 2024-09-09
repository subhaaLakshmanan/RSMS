package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Data
@Table(name = "payment_gateway_master", uniqueConstraints = { @UniqueConstraint(columnNames = "gateway_name") })
public class PaymentGatewayMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "requset_type")
	private String requesttype;
	@Column(name = "merchant_code")
	private String merchantcode;
	@Column(name = "currency_code")
	private String currencycode;
	@Column(name = "request_detail")
	private String requestdetail;
	@Lob
	@Column(name = "locator_url")
	private String locatorurl;
	private String iv;
	@Column(name = "api_key")
	private String apikey;
	@Column(name = "account_id")
	private String accountid;
	@Column(name = "return_url")
	private String returnurl;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@Column(name = "is_active")
	private boolean isactive;
	@Column(name = "gateway_name")
	private String gatewayname;
	private String extra1;
	private String extra2;
	@Column(name = "merchant_transaction_id")
	private String merchanttransactionid;
	@Column(name = "payment_status")
	private String paymentstatus;
	@Column(name = "return_payment_status")
	private String returnpaymentstatus;
	@Lob
	@Column(name = "mso_return_url")
	private String msoreturnurl;
	@Column(name = "sub_return_url")
	private String subreturnurl;

}
