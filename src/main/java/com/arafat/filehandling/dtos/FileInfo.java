package com.arafat.filehandling.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FileInfo {
    private String fileName;
    private String filePath;
    private Long fileSize;
    private String fileType;
}
