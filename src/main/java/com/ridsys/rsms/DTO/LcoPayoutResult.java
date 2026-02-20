package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class LcoPayoutResult {
	    
    private String label;

    // SPLIT_PAYOUT or SPLIT_TRANSACTION
    private String source;

    // from split_payouts
    private BigDecimal payoutAmount;

    // from split_transactions
    private BigDecimal transactionAmount;

    private String splitPayoutId;
    private String payoutId;
        
    private Double serviceCharge;
    private Double serviceTax;
    private Double splitPayoutPercentage;
    private String payoutDate;
    private Long accountNumber;
    private String bankName;
    private String bankTransactionId;
    private Boolean payoutStatus;

}
