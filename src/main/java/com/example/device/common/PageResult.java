package com.example.device.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {

    private List<T> list = Collections.emptyList();

    private Integer pageNum;

    private Integer pageSize;

    private Long total;
}
