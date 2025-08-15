package kh.edu.rupp.retailstore.exception;

import lombok.Builder;

import java.sql.Timestamp;

@Builder
public record BaseException(
        String code,
        String message,
        Timestamp timeStamp
) {
}
