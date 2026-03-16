package com.example.study1.entity;

import lombok.Data;

@Data
public class PeriodSearchRequest {
    private PeriodFilter filter;
    private SortCriteria sort;
    private Integer page = 0;
    private Integer size = 20;
}

