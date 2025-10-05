package com.example.demo_security_jwt.advice;

import com.example.demo_security_jwt.exceptions.HttpConflictException;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice // ControllerAdvice + ResponseBody
public class GlobalHandleException {
    // global - toàn cục
    // handle - xử lý
    // exception - lỗi

    // validate
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getFieldErrors();
        /**
         * {
         *     fullName: 'không được bỏ trống',
         *     email: 'không được bổ trống
         * }
         * */
        Map<String,String> errors = new HashMap<>();
        fieldErrors.forEach(err -> {
            errors.put(err.getField(),err.getDefaultMessage());
        });
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
    }

    // chuyên xử lý conflict
    @ExceptionHandler(HttpConflictException.class)
    public ResponseEntity<?> handleHttpConflictException(HttpConflictException e) {
        return new ResponseEntity<>(e.getMessage(),HttpStatus.CONFLICT);
    }



}
