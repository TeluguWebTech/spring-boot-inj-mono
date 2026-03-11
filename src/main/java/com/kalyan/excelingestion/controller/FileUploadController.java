
package com.kalyan.excelingestion.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.kalyan.excelingestion.service.FileService;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileUploadController {

    private final FileService fileService;

@PostMapping("/upload")
public ResponseEntity<?> uploadFile(
        @RequestParam("file") MultipartFile file) {

    try {

        fileService.processFile(file);

        return ResponseEntity.ok("File processed successfully");

    } catch (RuntimeException e){

        return ResponseEntity.status(409)
                .body(e.getMessage());
    }
}
}