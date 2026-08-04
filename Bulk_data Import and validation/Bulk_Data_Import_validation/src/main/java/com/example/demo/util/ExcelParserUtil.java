package com.example.demo.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.EmployeeDTO;

@Component
public class ExcelParserUtil {

    public List<EmployeeDTO> parse(MultipartFile file) throws IOException {

        List<EmployeeDTO> employeeList = new ArrayList<>();

        Workbook workbook = WorkbookFactory.create(file.getInputStream());

        Sheet sheet = workbook.getSheetAt(0);

        Iterator<Row> rows = sheet.iterator();

        if (rows.hasNext()) {
            rows.next();
        }

        while (rows.hasNext()) {

            Row row = rows.next();

            EmployeeDTO employee = new EmployeeDTO();

            employee.setName(row.getCell(0).getStringCellValue());
            employee.setEmail(row.getCell(1).getStringCellValue());
            employee.setDepartment(row.getCell(2).getStringCellValue());
            employee.setSalary(row.getCell(3).getNumericCellValue());

            employeeList.add(employee);
        }

        workbook.close();

        return employeeList;
    }
}