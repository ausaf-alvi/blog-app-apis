package com.codewithausaf.blog.services.impl;

import com.codewithausaf.blog.services.FileService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public String uploadImage(String folderPath, MultipartFile multipartFile) throws IOException {
        //File name eg abc.png
        String basicName=multipartFile.getOriginalFilename().replaceAll(" ","_");

        //generating random name to avoid conflicts
        String randomId= UUID.randomUUID().toString();
        String completeName=randomId.concat(basicName.substring(basicName.lastIndexOf(".")));
        //ex: <randomid>abc

        //get full path
        String filePath=folderPath+ File.separator+completeName;

        //create folder if not exists
        File folderPathObject=new File(folderPath);
        if(!folderPathObject.exists()){
            folderPathObject.mkdir();
        }

        //copy file to folder
        Files.copy(multipartFile.getInputStream(), Paths.get(filePath));

        return completeName;
    }

    @Override
    public InputStream getResource(String folderPath, String fileName) throws FileNotFoundException {
        String fullPath = folderPath+File.separator+fileName;
        InputStream is = new FileInputStream(fullPath);
        return is;
    }
}
