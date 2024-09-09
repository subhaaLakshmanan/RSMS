package com.ridsys.rsms.THREAD;

import java.util.List;

import org.springframework.stereotype.Service;

public class BulkDeactiveThread implements Runnable {
	Thread t;
	String name;
	List<String> smartcardlist;
	int base_package_id;
	String plan;
	int plantype;
	String role;
	int type;

	public BulkDeactiveThread(String thread, List<String> smartcardlist, int base_package_id, String plan,
			int plantype, String role, int type) {
		this.name = thread;
		t = new Thread(this, name);
		this.smartcardlist = smartcardlist;
		this.base_package_id = base_package_id;
		this.plan = plan;
		this.plantype = plantype;
		this.role = role;
		this.type = type;
		t.start();
		
	}

	@Override
	public void run() {
		try
		{
			
		}
		catch(Exception e)
		{
			System.out.println("Exception:"+e.getMessage());
		}

	}

}
