package com.ridsys.rsms.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AlacarteDaysDTO {
	private int days;

	public AlacarteDaysDTO(int days) {
		super();
		this.days = days;
	}

}
