package com.kalyan.excelingestion.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.kalyan.excelingestion.model.Product;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class ExcelParserService {

private final ValidationService validationService;


    public List<Product> parseExcel(MultipartFile file) throws Exception {

        List<Product> products = new ArrayList<>();

        Workbook workbook = new XSSFWorkbook(file.getInputStream());

        Sheet sheet = workbook.getSheetAt(0);

        Iterator<Row> rows = sheet.iterator();

        rows.next(); // skip header

        while (rows.hasNext()) {

            Row row = rows.next();

            Product product = new Product();

            product.setName(row.getCell(0).getStringCellValue());
            product.setPrice(row.getCell(1).getNumericCellValue());
            product.setDescription(row.getCell(2).getStringCellValue());

            validationService.validateProduct(product);

            products.add(product);
        }

        workbook.close();

        return products;
    }
}