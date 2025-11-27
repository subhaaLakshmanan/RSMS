package com.ridsys.rsms.responce;

import java.util.List;

import com.ridsys.rsms.DTO.ReconcialiationDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReconciliationResponse {
	private String message;
	private List<ReconcialiationDTO> data;

	public ReconciliationResponse(List<ReconcialiationDTO> data) {
		this.data = data;
		this.message = null;
	}

	// Constructor for message response
	public ReconciliationResponse(String message) {
		this.message = message;
		this.data = null;
	}
}
