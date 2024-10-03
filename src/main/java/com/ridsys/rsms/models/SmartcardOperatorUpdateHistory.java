package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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

    @Column(nullable = true, length = 255)
    private String smartcard;

    @Column(nullable = true)
    private Integer subId;

    @Column(nullable = true)
    private Integer oldOperatorId;

    @Column(nullable = true)
    private Integer newOperatorId;

    @Column(nullable = true)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String updatedDate;

    @Column(nullable = true)
    private Integer oldSubId;

    @Column(nullable = true)
    private Integer oldRetailerId;

    @Column(nullable = true)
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
