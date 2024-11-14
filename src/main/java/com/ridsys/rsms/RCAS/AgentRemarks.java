package com.ridsys.rsms.RCAS;

import org.springframework.stereotype.Component;

@Component
public class AgentRemarks {

	private static final String FIRST_TIME_ACTIVATION_B = "First Time Activation @B";
	private static final String FIRST_TIME_ACTIVATION = "First Time Activation";
	private static final String FIRST_TIME_ACTIVATION_LCO_B = "First Time Activation Lco @B";
	private static final String FIRST_TIME_ACTIVATION_LCO = "First Time Activation Lco";
	private static final String FIRST_TIME_ACTIVATION_SMS_OPERATOR_B = "First Time Activation SMS Operator @B";
	private static final String FIRST_TIME_ACTIVATION_SMS_OPERATOR = "First Time Activation SMS Operator";
	private static final String FIRST_TIME_ACTIVATION_SUBLCO_B = "First Time Activation SUBLCO @B";
	private static final String FIRST_TIME_ACTIVATION_SUBLCO = "First Time Activation SUBLCO";
	private static final String FIRST_TIME_ACTIVATION_SUBSCRIBER_B = "First Time Activation Subscriber @B";
	private static final String FIRST_TIME_ACTIVATION_SUBSCRIBER = "First Time Activation Subscriber";

	public String getUseAgentRemarksByRole(int role, int type) {
		// Determine the base remark based on the type
		String baseRemark;
		switch (role) {
		case 1:
			baseRemark = (type == 0) ? FIRST_TIME_ACTIVATION_B : FIRST_TIME_ACTIVATION;
			break;
		case 2:
			baseRemark = (type == 0) ? FIRST_TIME_ACTIVATION_LCO_B : FIRST_TIME_ACTIVATION_LCO;
			break;
		case 3:
			baseRemark = (type == 0) ? FIRST_TIME_ACTIVATION_SMS_OPERATOR_B : FIRST_TIME_ACTIVATION_SMS_OPERATOR;
			break;
		case 4:
			baseRemark = (type == 0) ? FIRST_TIME_ACTIVATION_SUBLCO_B : FIRST_TIME_ACTIVATION_SUBLCO;
			break;
		case 5:
			baseRemark = (type == 0) ? FIRST_TIME_ACTIVATION_SUBSCRIBER_B : FIRST_TIME_ACTIVATION_SUBSCRIBER;
			break;
		default:
			baseRemark = "";
			break;
		}
		return baseRemark;
	}
}
