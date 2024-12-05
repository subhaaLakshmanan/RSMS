package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
@Entity
@Data
@Table(name="bulk_request_master")
public class BulkRequestMaster {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "operator_id")
    private Integer operatorId=0;

    @Column(name = "action", length = 45)
    private String action;

    @Column(name = "useragent")
    private Integer useragent=0;

    @Column(name = "created_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;

    @Column(name = "status")
    private Integer status=0;

}
