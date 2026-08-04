package com.example.demo.dto;

import java.time.LocalDateTime;

public class ImportJobDTO {

    private Long id;
    private String fileName;
    private String status;
    private LocalDateTime createdAt;
    private Integer totalRecords;
    private Integer successRecords;
    private Integer failedRecords;

    public ImportJobDTO() {
    }

    public ImportJobDTO(Long id, String fileName, String status,
                        LocalDateTime createdAt,
                        Integer totalRecords,
                        Integer successRecords,
                        Integer failedRecords) {

        this.id = id;
        this.fileName = fileName;
        this.status = status;
        this.createdAt = createdAt;
        this.totalRecords = totalRecords;
        this.successRecords = successRecords;
        this.failedRecords = failedRecords;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(Integer totalRecords) {
        this.totalRecords = totalRecords;
    }

    public Integer getSuccessRecords() {
        return successRecords;
    }

    public void setSuccessRecords(Integer successRecords) {
        this.successRecords = successRecords;
    }

    public Integer getFailedRecords() {
        return failedRecords;
    }

    public void setFailedRecords(Integer failedRecords) {
        this.failedRecords = failedRecords;
    }
}