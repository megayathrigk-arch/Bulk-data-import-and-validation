package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.ImportResponse;
import com.example.demo.entity.ImportJob;
import com.example.demo.service.ImportService;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    @Autowired
    private ImportService importService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ImportResponse> uploadFile(
            @RequestParam("file") MultipartFile file) {
    	
    	
    	

        if (file.isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(new ImportResponse(
                            null,
                            "FAILED",
                            "File is empty"));
        }

        String fileName = file.getOriginalFilename();

        if (!(fileName.endsWith(".csv")
                || fileName.endsWith(".xlsx")
                || fileName.endsWith(".xls"))) {

            return ResponseEntity.badRequest()
                    .body(new ImportResponse(
                            null,
                            "FAILED",
                            "Only CSV and Excel files are allowed"));
        }

        ImportJob job = importService.createImportJob(file);

        importService.processFile(file, job);

        ImportResponse response = new ImportResponse(
                job.getId(),
                job.getStatus(),
                "File imported successfully");

        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }
}