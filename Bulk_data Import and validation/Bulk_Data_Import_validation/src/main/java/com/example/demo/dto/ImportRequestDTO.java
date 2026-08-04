package com.example.demo.dto;

public class ImportRequestDTO {

    private String fileName;

    public ImportRequestDTO() {
    }

    public ImportRequestDTO(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}