package com.ridsys.rsms.THREAD;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.responce.MessageResponse;

public class BulkServiceStart {
	 String bulk_start = "";
	    String bulk_stop = "";
	    @Autowired
	    private MsoMasterRepository msomasterRepository;
	    
	    public String bulk_service_start() {
	        try {
	        	BulkServiceStart a = new BulkServiceStart();
	            String result = a.bulkPackageStart();
	           return result;

	        } catch (Exception e) {
	            System.out.println("Exception in bulk service start:" + e.getMessage());
	            return e.getMessage();
	        }
	    }
	    public String bulkPackageStart() throws ClassNotFoundException {
	        boolean iserror = true;
	        String status = "";
	        try {
	
	            bulk_start = msomasterRepository.getBulkStart();
	            bulk_stop = msomasterRepository.getBulkStop();
	            String[] commands = {bulk_stop, bulk_start};
	            String output = "";

	            for (String c : commands) {
	                Process process = Runtime.getRuntime().exec(c, null, null);
	                BufferedReader in = new BufferedReader(new InputStreamReader(process.getInputStream()));
	                String line = null;

	                while ((line = in.readLine()) != null) {
	                    output += ("\n" + line);

	                }
	                Thread.sleep(2000);
	            }
	            status += output;

	        } catch (IOException | InterruptedException e) {
	            iserror = false;
	            status += e.getMessage();
	        }
	
	        return status;
	    }
	    public String bulk_service_stop() {
	        try {
	        	BulkServiceStart a = new BulkServiceStart();
	            String result = a.bulkPackageStop();
	            return result;

	        } catch (Exception e) {
	            System.out.println("Exception in bulk service stop:" + e.getMessage());
	            return e.getMessage();
	        }
	    }
	    public String bulkPackageStop() throws ClassNotFoundException {
	        boolean iserror = true;
	        String status = "";
	        try {
	
	            bulk_stop = msomasterRepository.getBulkStop();

	            String output = "";

	            Process process = Runtime.getRuntime().exec(bulk_stop, null, null);
	            BufferedReader in = new BufferedReader(new InputStreamReader(process.getInputStream()));
	            String line = null;

	            while ((line = in.readLine()) != null) {
	                output += ("\n" + line);
	            }

	            status += output;

	        } catch (IOException e) {
	            iserror = false;
	            status += e.getMessage();
	        }

	        return status;
	    }
}
