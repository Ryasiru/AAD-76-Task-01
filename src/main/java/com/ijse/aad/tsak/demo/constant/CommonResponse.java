package com.ijse.aad.tsak.demo.constant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommonResponse {

    private int status;
    private Object body;
    private String message;

    public CommonResponse(Object body, String message) {
        this.body = body;
        this.message = message;
    }
}
