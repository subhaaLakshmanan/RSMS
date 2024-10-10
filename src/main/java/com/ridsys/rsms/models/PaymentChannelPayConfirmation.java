package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class PaymentChannelPayConfirmation {
private String newexpirydate;
private int days;
private boolean shownewexpirydate;
private boolean isdays;
}
