package com.example.Kouvee.utils;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class ImageFormating {
    public static void startAndSave(InputStream inputStream, String dir, String filename) throws Exception {
        try  {
            writeImage(dir, filename, inputStream);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    private static void writeImage(String dir, String filename, InputStream is) throws IOException {
        BufferedImage image = ImageIO.read(is);
        BufferedImage imageRGB = new BufferedImage(image.getWidth(),
                image.getHeight(), BufferedImage.TYPE_INT_RGB);
        imageRGB.createGraphics().drawImage(image, 0, 0, Color.WHITE, null);

        File outputFile = new File(dir + File.separator + filename + ".jpg");

        ImageWriter writer = ImageIO.getImageWritersByFormatName("jpg").next();

        ImageOutputStream ios = ImageIO.createImageOutputStream(outputFile);
        writer.setOutput(ios);

        ImageWriteParam param = writer.getDefaultWriteParam();

        param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
        param.setCompressionQuality(0.75f);  // Change the quality value you prefer

        writer.write(null, new IIOImage(imageRGB, null, null), param);
    }
}
