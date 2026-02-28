package com.dailycodebuffer.spring_data_jpa.dtos;

public record ErrorRecord(String message,
                          int status, String error) {

}
