package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Model.getModelList", query = "select id,SUBSTRING(model_name,2,3) as modelname from model_master where isactive=true  order by id desc", resultSetMapping = "Mapping.GetModelList")
@SqlResultSetMapping(name = "Mapping.GetModelList", classes = {
		@ConstructorResult(targetClass = Model.class, columns = { @ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "modelname", type = String.class),

		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "model_master")
public class Model {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "model_name")
	private String modelname;
	@Column(name = "created_date")
	private String createddate;
	private boolean isactive = true;

	public Model(int id, String modelname) {
		super();
		this.id = id;
		this.modelname = modelname;
	}

}
