package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="smartcard_operator_update_history")
public class SmartcardOperatorUpdateHistory {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 255)
    private String smartcard;

    @Column(name="sub_id")
    private Integer subId;

    @Column(name="old_operator_id")
    private Integer oldOperatorId;

    @Column(name = "new_operator_id")
    private Integer newOperatorId;

    @Column(name="updated_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String updatedDate;

    @Column(name="old_sub_id")
    private Integer oldSubId;

    @Column(name="old_retailer_id")
    private Integer oldRetailerId;

    @Column(name="new_retailer_id")
    private Integer newRetailerId;

	public SmartcardOperatorUpdateHistory(String smartcard, Integer subId, Integer oldOperatorId, Integer newOperatorId,
			 Integer oldSubId,String updatedDate) {
		super();
		this.smartcard = smartcard;
		this.subId = subId;
		this.oldOperatorId = oldOperatorId;
		this.newOperatorId = newOperatorId;
		this.updatedDate = updatedDate;
		this.oldSubId = oldSubId;
	}

    
}
