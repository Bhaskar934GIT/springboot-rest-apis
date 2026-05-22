package com.api.dto;

import java.util.List;

public class EmployeeResponseDto {

    private List<EmployeeDto> content;

    private int pageNo;
    private int pageSize;

    private long totalElements;
    private int totalPages;

    private boolean lastPage;

    public List<EmployeeDto> getContent() {
        return content;
    }

    public void setContent(List<EmployeeDto> content) {
        this.content = content;
    }

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public boolean isLastPage() {
        return lastPage;
    }

    public void setLastPage(boolean lastPage) {
        this.lastPage = lastPage;
    }
}