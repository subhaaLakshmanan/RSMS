package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "PlanType.getActivePlantypeList", query = "select id,plantype from plantype where isactive=true", resultSetMapping = "Mapping.GetActivePlanlist")
@SqlResultSetMapping(name = "Mapping.GetActivePlanlist", classes = {
		@ConstructorResult(targetClass = PlanType.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "plantype", type = String.class),
				

		}) })


@Entity
@Data
@NoArgsConstructor
@Table(name="plantype")
public class PlanType {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(name = "plantype", unique = true, nullable = false, length = 20)
	    private String plantype;

	    @Column(name = "createddate", nullable = false, updatable = false)
	    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	    private String createddate;

	    @Column(name = "updateddate")
	    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	    private String updateddate;

	    @Column(name = "isactive", nullable = false)
	    private Boolean isactive;

		public PlanType(Integer id, String plantype) {
			super();
			System.out.println("id:"+id+"plantype:"+plantype);
			this.id = id;
			this.plantype = plantype;
		
		}

	    
	    
}
