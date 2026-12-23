package com.sowhat.shopacc.service;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.ServletContext;

@Service
public class UploadService {
    private final ServletContext servletContext;

    public UploadService(ServletContext servletContext) {
        this.servletContext = servletContext;
    }

    public String uploadFile(MultipartFile file, String uploadDir) {
        String rootPath = this.servletContext.getRealPath("/resources/images");
        String finalName = "";
        File dir = new File(rootPath + File.separator + uploadDir);
        if (!dir.exists())
            dir.mkdirs();

        finalName = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        File serverFile = new File(
                dir.getAbsoluteFile() + File.separator + finalName);

        try (BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(serverFile))) {
            outputStream.write(file.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }

        return finalName;

    }
}
