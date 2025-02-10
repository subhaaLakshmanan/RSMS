package com.ridsys.rsms.models;

import lombok.Data;

@Data
public class SynchronizationData {
	   private String smcard;
	    private int packId;
	    private String actDate;
	    private String exDate;
	    private String activity;
	    private String sts;
	    private String type;
	    
		public SynchronizationData(String smcard, int packId, String actDate, String exDate, String activity,
				String sts, String type) {
			super();
			this.smcard = smcard;
			this.packId = packId;
			this.actDate = actDate;
			this.exDate = exDate;
			this.activity = activity;
			this.sts = sts;
			this.type = type;
		}
	    
}
