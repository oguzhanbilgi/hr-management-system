package com.jforce.hr.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public class HrAPIException extends RuntimeException{
    private HttpStatus status;
    private String message;
}
