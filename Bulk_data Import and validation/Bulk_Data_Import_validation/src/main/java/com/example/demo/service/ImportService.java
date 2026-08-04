package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.ImportJob;
import com.example.demo.entity.ImportRecord;
import com.example.demo.repository.ImportJobRepository;
import com.example.demo.repository.ImportRecordRepository;
import com.example.demo.util.CsvParserUtil;
import com.example.demo.util.ExcelParserUtil;

@Service
public class ImportService {

    @Autowired
    private ImportJobRepository importJobRepository;

    @Autowired
    private ImportRecordRepository importRecordRepository;

    @Autowired
    private CsvParserUtil csvParserUtil;

    @Autowired
    private ExcelParserUtil excelParserUtil;

    public ImportJob createImportJob(MultipartFile file) {

        ImportJob job = new ImportJob();

        job.setFileName(file.getOriginalFilename());
        job.setStatus("PROCESSING");
        job.setTotalRecords(0);
        job.setSuccessRecords(0);
        job.setFailedRecords(0);
        job.setCreatedAt(LocalDateTime.now());

        return importJobRepository.save(job);
    }

    public void processFile(MultipartFile file, ImportJob job) {

        try {

            List<EmployeeDTO> employeeList;

            if (file.getOriginalFilename().toLowerCase().endsWith(".csv")) {
                employeeList = csvParserUtil.parse(file);
            } else {
                employeeList = excelParserUtil.parse(file);
            }

            job.setTotalRecords(employeeList.size());

            for (EmployeeDTO employee : employeeList) {

                ImportRecord record = new ImportRecord();

                record.setJobId(job.getId());
                record.setName(employee.getName());
                record.setEmail(employee.getEmail());
                record.setDepartment(employee.getDepartment());
                record.setSalary(employee.getSalary());

                String validation = validateEmployee(employee);

                if (validation.equals("VALID")) {

                    record.setStatus("SUCCESS");
                    record.setErrorMessage(null);

                    job.setSuccessRecords(job.getSuccessRecords() + 1);

                } else {

                    record.setStatus("FAILED");
                    record.setErrorMessage(validation);

                    job.setFailedRecords(job.getFailedRecords() + 1);
                }

                importRecordRepository.save(record);
            }

            job.setStatus("COMPLETED");
            job.setCompletedAt(LocalDateTime.now());

        } catch (Exception e) {

            job.setStatus("FAILED");
            job.setCompletedAt(LocalDateTime.now());
        }

        importJobRepository.save(job);
    }

    private String validateEmployee(EmployeeDTO employee) {

        if (employee.getName() == null || employee.getName().trim().isEmpty()) {
            return "Name is required";
        }

        if (employee.getEmail() == null || employee.getEmail().trim().isEmpty()) {
            return "Email is required";
        }

        if (!employee.getEmail().contains("@")) {
            return "Invalid email";
        }

        if (employee.getDepartment() == null || employee.getDepartment().trim().isEmpty()) {
            return "Department is required";
        }

        if (employee.getSalary() == null || employee.getSalary() <= 0) {
            return "Invalid salary";
        }

        return "VALID";
    }
}