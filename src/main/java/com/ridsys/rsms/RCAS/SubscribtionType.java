package com.ridsys.rsms.RCAS;

import org.springframework.stereotype.Component;

@Component
public class SubscribtionType {
	public int SUSPEND = 1;
	public int RESUSPEND = 2;
	public int RESUME = 3;
	public int REFREASH = 4;
	public int REACTIVATION = 5;
	public int DEACTIVATION = 6;
	public int SUBSCRIPTION_CHANGE = 7;
	public int BULK = 8;
}
