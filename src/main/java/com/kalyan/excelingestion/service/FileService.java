package com.kalyan.excelingestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.security.MessageDigest;
import java.util.Base64;

import lombok.RequiredArgsConstructor;

import com.kalyan.excelingestion.model.Product;
import com.kalyan.excelingestion.model.FileMetadata;
import com.kalyan.excelingestion.repository.ProductRepository;
import com.kalyan.excelingestion.repository.FileMetadataRepository;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileMetadataRepository metadataRepository;
    private final ExcelParserService parserService;
    private final ProductRepository productRepository;
    private final ValidationService validationService;

public void processFile(MultipartFile file) {

    try {

        String checksum = generateChecksum(file);

        Optional<FileMetadata> existing =
                metadataRepository.findByChecksum(checksum);

        if(existing.isPresent()){
            throw new RuntimeException("File already processed");
        } 

        FileMetadata metadata = new FileMetadata();
        metadata.setFileName(file.getOriginalFilename());
        metadata.setSize(file.getSize());
        metadata.setStatus("UPLOADED");
        metadata.setChecksum(checksum);

        metadataRepository.save(metadata);

        List<Product> products = parserService.parseExcel(file);

        for(Product product : products){
            validationService.validateProduct(product);
        }

        productRepository.saveAll(products);

        metadata.setStatus("PROCESSED");
        metadataRepository.save(metadata);

    } catch (Exception e) {
        throw new RuntimeException(e.getMessage());
    }
}
    private String generateChecksum(MultipartFile file) throws Exception {

    MessageDigest digest = MessageDigest.getInstance("SHA-256");

    byte[] hash = digest.digest(file.getBytes());

    return Base64.getEncoder().encodeToString(hash);
}
}