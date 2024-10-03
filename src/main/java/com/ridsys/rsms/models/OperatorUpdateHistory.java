package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.annotation.Generated;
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
@Table(name="operator_update_history")
public class OperatorUpdateHistory {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = true,name = "old_operator_id")
    private Integer oldOperatorId;

    @Column(nullable = true,name = "new_operator_id")
    private Integer newOperatorId;

    @Column(nullable = true,name = "updated_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String updatedDate;

    @Column(nullable = true,name = "sub_id")
    private Integer subId;

    @Column(nullable = true, length = 255)
    private String smartcard;

	public OperatorUpdateHistory(Integer oldOperatorId, Integer newOperatorId, Integer subId,
			String smartcard, String updatedDate) {
		super();
		this.oldOperatorId = oldOperatorId;
		this.newOperatorId = newOperatorId;
		this.updatedDate = updatedDate;
		this.subId = subId;
		this.smartcard = smartcard;
	}

    
}
