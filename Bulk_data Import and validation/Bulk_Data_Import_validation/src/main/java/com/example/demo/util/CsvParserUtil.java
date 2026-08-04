package com.example.demo.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.EmployeeDTO;

@Component
public class CsvParserUtil {

    public List<EmployeeDTO> parse(MultipartFile file) throws IOException {

        List<EmployeeDTO> employeeList = new ArrayList<>();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream()));

        Iterable<CSVRecord> records = CSVFormat.DEFAULT
                .withFirstRecordAsHeader()
                .parse(reader);

        for (CSVRecord record : records) {

            EmployeeDTO employee = new EmployeeDTO();

            employee.setName(record.get("name"));
            employee.setEmail(record.get("email"));
            employee.setDepartment(record.get("department"));
            employee.setSalary(Double.parseDouble(record.get("salary")));

            employeeList.add(employee);
        }

        return employeeList;
    }
}