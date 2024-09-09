package com.ridsys.rsms.request;

import org.antlr.v4.runtime.misc.NotNull;

import lombok.Data;

@Data
public class smartcardInventoryRequest {
@NotNull
private String smartcard;
@NotNull
private String operatorid;
@NotNull
private boolean isemi;
@NotNull
private double totalamount;


}
