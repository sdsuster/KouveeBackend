package com.example.Kouvee.services;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {
    String uploadImage(MultipartFile file, String dir, String fileName)throws Exception;
    byte[] downloadFile(String dir, String fileName)throws IOException;
}
