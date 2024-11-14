package com.ridsys.rsms.TELECAS;

import java.text.SimpleDateFormat;
import java.util.Date;

public class dateconversion {
	 public int getcurrentyear()
	    {
	        String year=new SimpleDateFormat("yyyy").format(new Date());
	        int year1=Integer.valueOf(year);
	        return year1;
	    }
	     public int getcurrentmonth()
	    {
	        String Month=new SimpleDateFormat("MM").format(new Date());
	        int m1=Integer.valueOf(Month);
	        return m1;
	    }
	      public int getcurrentday()
	    {
	        String d=new SimpleDateFormat("dd").format(new Date());
	        int d1=Integer.valueOf(d);
	        return d1;
	    }
}
