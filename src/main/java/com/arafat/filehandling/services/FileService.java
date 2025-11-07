package com.arafat.filehandling.services;

import com.arafat.filehandling.dtos.FileInfo;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.net.MalformedURLException;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface FileService {
    String uploadFile(MultipartFile file);
    String uploadFile(MultipartFile[] file);
    List<FileInfo> filesList();
    boolean deleteFile(String fileName);
    Resource downloadFile(String fileName) throws MalformedURLException;
    CompletableFuture<String> uploadFileAsync(MultipartFile[] file);
}
