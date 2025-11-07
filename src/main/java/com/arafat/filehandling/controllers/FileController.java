package com.arafat.filehandling.controllers;

import com.arafat.filehandling.dtos.FileInfo;
import com.arafat.filehandling.services.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileController {
    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file
    ) {
        if (file.isEmpty()) {
            return new ResponseEntity<>("File is empty", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(fileService.uploadFile(file), HttpStatus.OK);
    }

    @PostMapping("/uploadFiles")
    public ResponseEntity<String> uploadFiles(
            @RequestParam("files")  MultipartFile[] files
    ){
        if (
                files == null ||
                files.length == 0 ||
                Arrays.stream(files).allMatch(MultipartFile::isEmpty)
        ) {
            return new ResponseEntity<>("File list is empty", HttpStatus.BAD_REQUEST);
        }

        System.out.println(Arrays.toString(files));
        return new ResponseEntity<>(fileService.uploadFile(files), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<FileInfo>> listFiles() {
        return new ResponseEntity<>(fileService.filesList(), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{fileName}")
    public ResponseEntity<String> deleteFile(
            @PathVariable("fileName") String fileName
    ) {
        if (fileService.deleteFile(fileName)) {
            return new ResponseEntity<>("File deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("File not found", HttpStatus.NOT_FOUND);
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable("fileName") String fileName
    ) {
        try {
            var downloadableFile = fileService.downloadFile(fileName);
            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"" + downloadableFile.getFilename() + "\"")
                    .body(downloadableFile);
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/asyncUpload")
    public ResponseEntity<CompletableFuture<String>> listFilesAsync(
            @RequestParam("files")  MultipartFile[] files
    ) {
        return ResponseEntity.ok(fileService.uploadFileAsync(files));
    }
}
