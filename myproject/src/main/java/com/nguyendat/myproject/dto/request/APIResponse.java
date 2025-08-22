package com.nguyendat.myproject.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class APIResponse<T> {
    private int code =2003;
    private String message;
    private T result;
}
