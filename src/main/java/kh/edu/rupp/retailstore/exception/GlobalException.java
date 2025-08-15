package kh.edu.rupp.retailstore.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.sql.SQLDataException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handle(ResponseStatusException ex) {
        Map<String, String> map = new HashMap<>();
        map.put("code", String.valueOf(ex.getStatusCode().value()));
        map.put("status",ex.getStatusCode().toString());
        map.put("error", ex.getReason());
        return ResponseEntity.status(ex.getStatusCode()).body(map);
    }
}
