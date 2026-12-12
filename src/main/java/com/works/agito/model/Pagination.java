package com.works.agito.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Pagination {
    private Integer page;
    private Integer per_page;
    private Integer total_items;
    private Integer total_pages;
}
