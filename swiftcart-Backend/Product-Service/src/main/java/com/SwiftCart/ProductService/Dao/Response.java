package com.SwiftCart.ProductService.Dao;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Response {

    private String message;
    private Object data;
    private int status;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    // Convenience constructor for default 200 OK
    public Response(String message, Object data) {
        this.message = message;
        this.data = data;
        this.status = HttpStatus.OK.value();
        this.timestamp = LocalDateTime.now();
    }

    // Convenience constructor for custom status
    public Response(String message, Object data, HttpStatus status) {
        this.message = message;
        this.data = data;
        this.status = status.value();
        this.timestamp = LocalDateTime.now();
    }
}
