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
@Table(name="block_history")
public class BlockHistory {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "smartcard", length = 255)
    private String smartcard;

    @Column(name = "sub_id")
    private Integer subId;

    @Column(name = "box_id", length = 255)
    private String boxId;

    @Column(name = "operator_id")
    private Integer operatorId=0;

    @Column(name = "log_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String logDate;

    @Column(name = "updated_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String updatedDate;

    @Column(name = "isactive")
    private Boolean isActive=true;

    @Column(name = "remarks1", length = 255)
    private String remarks1;

    @Column(name = "castype")
    private Integer castype=0;

    @Column(name = "package_id")
    private Integer packageId=0;

}
