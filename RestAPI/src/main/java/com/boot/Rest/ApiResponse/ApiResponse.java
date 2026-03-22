package com.boot.Rest.ApiResponse;

import java.time.LocalDateTime;

public class ApiResponse<T> {

	private int status;
	private String message;
	private T data;
	private LocalDateTime timeStamp;
	
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}
	public ApiResponse(int status, String message, T data, LocalDateTime timeStamp) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
		this.timeStamp = timeStamp;
	}
	
	
}
