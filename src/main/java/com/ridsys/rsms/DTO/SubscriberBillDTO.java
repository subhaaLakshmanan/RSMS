package com.ridsys.rsms.DTO;

import java.util.List;

import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.SubscriberMst;

import lombok.Data;

@Data
public class SubscriberBillDTO {
	private int subscriberid;
    private MsoMaster msoMaster;
    private List<String> smartcards;
    private SubscriberMst subscriber;
    private Operator operator;
    private String fromDate;
    private String toDate;
    private String rptDate;
    private String rptDate2;
    private String monthName;
    private double totalPackageAmount;
    private double totalAddonAmount;
    private double totalAlaCarteAmount;
    private double totalCustomerAmount;
    private String billNo;
    private List<RechargeLogDTO> rechargeList;
    
}
