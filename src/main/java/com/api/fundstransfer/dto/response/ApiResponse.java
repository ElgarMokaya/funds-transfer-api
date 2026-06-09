package com.api.fundstransfer.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ApiResponse <T>{
    private boolean success;
    private String message;
    private T data;
}
