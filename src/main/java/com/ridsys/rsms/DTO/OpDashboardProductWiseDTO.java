package com.ridsys.rsms.DTO;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.persistence.ColumnResult;

import com.ridsys.rsms.models.Subscriber;

import lombok.Data;

@Data
public class OpDashboardProductWiseDTO {

	private int packageid;
	private String productname;
	private BigDecimal rate;
	private int subcount;
	private List<String> subscriberdetails;
	private List<Subscriber> subscriberList=new ArrayList<>();

	public OpDashboardProductWiseDTO(int packageid, String productname, BigDecimal rate, int subcount,
			String subscriberdetails) {
		super();
		this.packageid = packageid;
		this.productname = productname;
		this.rate = rate;
		this.subcount = subcount;
//		this.subscriberdetails = Arrays.asList(subscriberdetails.split("\n"));
		 // Check if subscriberdetails is not null or empty
	    if (subscriberdetails != null && !subscriberdetails.isEmpty()) {

	        // Split the subscriberdetails by new line to get individual rows
	        String[] detailsArray = subscriberdetails.split("\n");

	      
	        // Iterate through each row (each subscriber's data)
	        for (String detail : detailsArray) {
	            // Split the row by '|' to separate individual fields
	            String[] detailsArr = detail.split("\\|");

	            // Ensure that there are exactly 6 fields
	            if (detailsArr.length == 6) {
	           
	                String customername = detailsArr[0].trim();
	                String mobileno = detailsArr[1].trim();
	                String smartcard = detailsArr[2].trim();
	                String boxid = detailsArr[3].trim();
	                String createddate = detailsArr[4].trim();
	                String expirydate = detailsArr[5].trim();

	                // Output the details (or use them for any further processing)
	                System.out.println("Customer Name: " + customername);
	                System.out.println("Mobile No: " + mobileno);
	                System.out.println("Smartcard: " + smartcard);
	                System.out.println("Box ID: " + boxid);
	                System.out.println("Created Date: " + createddate);
	                System.out.println("Expiry Date: " + expirydate);
	                System.out.println("------"); // Separator
	                
	                Subscriber subscriber = new Subscriber(customername, mobileno, smartcard, boxid, createddate, expirydate);

                    // Add this subscriber to the list
                    this.subscriberList.add(subscriber);

	            } else {
	                // If the row format is invalid, print an error message
	                System.out.println("Invalid data format for row: " + detail);
	            }
	        }

//	        this.subscriberdetails = new ArrayList<>();
//            for (Subscriber subscriber : subscriberList) {
//                // For example, just adding the formatted string back to the list (if needed)
//                this.subscriberdetails.add(subscriber.toString());
//            }
	    }
	}

}
