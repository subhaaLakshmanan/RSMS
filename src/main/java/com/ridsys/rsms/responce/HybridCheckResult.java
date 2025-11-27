package com.ridsys.rsms.responce;

import org.springframework.http.ResponseEntity;

public class HybridCheckResult {
	private Boolean success;
	private String message;
	private ResponseEntity<?> errorResponse;

	public HybridCheckResult(Boolean success) {
		this.success = success;
		this.errorResponse = null;
	}

	// Constructor for error response
	public HybridCheckResult(ResponseEntity<?> errorResponse) {
		this.success = null;
		this.errorResponse = errorResponse;
	}

	// Check if the result contains an error
	public boolean hasError() {
		return this.errorResponse != null;
	}

	public Boolean getSuccess() {
		return success;
	}

	public ResponseEntity<?> getErrorResponse() {
		return errorResponse;
	}
	
	public HybridCheckResult(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
}
