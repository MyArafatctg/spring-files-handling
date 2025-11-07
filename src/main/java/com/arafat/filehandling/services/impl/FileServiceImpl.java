package com.arafat.filehandling.services.impl;

import com.arafat.filehandling.dtos.FileInfo;
import com.arafat.filehandling.services.FileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

@Service
public class FileServiceImpl implements FileService {

    @Value("${file.upload-dir}")
    private String filePath;

    @Override
    public String uploadFile(MultipartFile file) {
        if (file.isEmpty()) {
            return "File is empty";
        }

        try {
            File uploadedFile = new File(filePath, Objects.requireNonNull(file.getOriginalFilename()));
            file.transferTo(uploadedFile);
            return "File uploaded successfully: "  + uploadedFile.getAbsolutePath();
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    @Override
    public String uploadFile(MultipartFile[] files) {
        for (MultipartFile file : files) {
            if (file.isEmpty()) {
                return "File is empty";
            }
            uploadFile(file);
        }
        return "uploaded " + files.length + " files successfully";
    }

    @Override
    public List<FileInfo> filesList() {
        File folder = new File(filePath);
        List<FileInfo> files = new ArrayList<>();

        if (folder.listFiles() != null) {
            for (File file : Objects.requireNonNull(folder.listFiles())) {
                files.add(new FileInfo(
                        file.getName(),
                        file.getPath(),
                        file.length(),
                        null
                ));

            }
        }
        return files;
    }

    @Override
    public boolean deleteFile(String fileName) {
        File file = new File(filePath, Objects.requireNonNull(fileName));
        if (file.exists() && file.isFile()) {
            return file.delete();
        }
        return false;
    }

    @Override
    public Resource downloadFile(String fileName) throws MalformedURLException {

        Path downloadFilePath = Paths.get(filePath).resolve(fileName).normalize();
        Resource resource = new UrlResource(downloadFilePath.toUri());

        if (resource.exists() || resource.isReadable()) {
            return resource;
        }
        return null;
    }

    @Override
    @Async
    public CompletableFuture<String> uploadFileAsync(MultipartFile[] file) {
        try {
            uploadFile(file);
            return CompletableFuture.completedFuture("File uploaded successfully");
        } catch (Exception e) {
            return CompletableFuture.completedFuture(e.getMessage());
        }
    }
}
