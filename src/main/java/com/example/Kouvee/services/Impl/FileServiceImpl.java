package com.example.Kouvee.services.Impl;

import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.services.FileService;
import com.example.Kouvee.utils.ImageFormating;
import org.apache.tomcat.util.http.fileupload.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;


import java.io.*;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;

@Service
public class FileServiceImpl implements FileService {

    private static final String BASE_PATH = System.getProperty("user.dir") + "\\storage\\";

    public static final String USER_PROFILE_PICS_FILE_DIR = "user-images";
    public static final String PRODUCT_PICS_FILE_DIR = "product-images";
    public static final String USER_PICS_FILE_DIR = "user-images";
    private static final String BUCKET_NAME = "t-science-253809.appspot.com";
//    private static Storage storage = StorageOptions.getDefaultInstance().getService();


    @Autowired
    ImageFormating imageFormating;

    @Autowired
    private Environment environment;

    @Override
    public String uploadImage(MultipartFile file, String dir, String fileName) throws Exception {
        String folderPath = "";
        if(environment.getActiveProfiles().length>0  && environment.getActiveProfiles()[0].equals("gcp")){
            folderPath =  dir ;

        }else{
             folderPath = BASE_PATH + File.separator + dir ;
        }
        try {
            imageFormating.startAndSave(file.getInputStream(), folderPath, fileName);
            return StringUtils.cleanPath(APIConstant.FILE + File.separator + dir + File.separator + fileName );
        }catch (NoSuchFileException e){
            new File(folderPath).mkdirs();
            e.printStackTrace();
            throw  e;
        }
        catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public byte[] downloadFile(String dir, String fileName) throws IOException {
        String path = BASE_PATH + File.separator + dir + File.separator + fileName + ".jpg";
        if(environment.getActiveProfiles().length>0  && environment.getActiveProfiles()[0].equals("gcp")){
//            Blob blob = storage.get(BlobId.of(BUCKET_NAME,  dir + "/" + fileName + ".jpg"));
//            if(blob == null){
//                return null;
//            }
//            ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
//            blob.downloadTo(arrayOutputStream);

//            return arrayOutputStream.toByteArray();
            return  null;
        }else{
            File file = new File(path);

            if (!file.exists()) return null;

            InputStream in = new FileInputStream(file);
            byte[] buf = new byte[in.available()];
            IOUtils.readFully(in, buf);
            in.read(buf);
            return buf;
        }
    }

}
