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
    private Integer operatorId;

    @Column(name = "log_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String logDate;

    @Column(name = "updated_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String updatedDate;

    @Column(name = "isactive")
    private Boolean isActive;

    @Column(name = "remarks1", length = 255)
    private String remarks1;

    @Column(name = "castype")
    private Integer castype;

    @Column(name = "package_id")
    private Integer packageId;

}
