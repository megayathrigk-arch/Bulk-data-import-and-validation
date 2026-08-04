package com.example.demo.dto;

public class ImportRecordDTO {

    private Long id;
    private Long jobId;
    private String data;
    private String status;
    private String errorMessage;

    public ImportRecordDTO() {
    }

    public ImportRecordDTO(Long id, Long jobId, String data,
                           String status, String errorMessage) {
        this.id = id;
        this.jobId = jobId;
        this.data = data;
        this.status = status;
        this.errorMessage = errorMessage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}