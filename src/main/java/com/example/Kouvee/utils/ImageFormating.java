package com.example.Kouvee.utils;

import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;

@Component
public class ImageFormating {

    private static final String BUCKET_NAME = "t-science-253809.appspot.com";
    private static Storage storage = StorageOptions.getDefaultInstance().getService();

    @Autowired
    private Environment environment;

    public void startAndSave(InputStream inputStream, String dir, String filename) throws Exception {
        try  {
            writeImage(dir, filename, inputStream);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }


    private void writeImage(String dir, String filename, InputStream is) throws IOException {
        BufferedImage image = ImageIO.read(is);
        BufferedImage imageRGB = new BufferedImage(image.getWidth(),
                image.getHeight(), BufferedImage.TYPE_INT_RGB);
        imageRGB.createGraphics().drawImage(image, 0, 0, Color.WHITE, null);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        File outputFile = new File(dir + File.separator + filename + ".jpg");

        ImageWriter writer = ImageIO.getImageWritersByFormatName("jpg").next();

        ImageOutputStream ios = ImageIO.createImageOutputStream(outputStream);
        writer.setOutput(ios);

        ImageWriteParam param = writer.getDefaultWriteParam();

        param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
        param.setCompressionQuality(0.75f);  // Change the quality value you prefer

        writer.write(null, new IIOImage(imageRGB, null, null), param);

        if(environment.getActiveProfiles().length>0  && environment.getActiveProfiles()[0].equals("gcp")){
            BlobId blobId = BlobId.of(BUCKET_NAME, dir + "/" + filename + ".jpg");
            BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();
            storage.create(blobInfo, outputStream.toByteArray());
        }else{
            FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
            fileOutputStream.write(outputStream.toByteArray());
        }

        is.close();
        ios.close();
        writer.dispose();
    }
}
