package com.example.device.dto;

import lombok.EqualsAndHashCode;
import lombok.Data;

@Data
@EqualsAndHashCode(callSuper = true)
public class LogQueryRequest extends BasePageQuery {

    private String username;
    private String moduleName;
    private String operationResult;
}
