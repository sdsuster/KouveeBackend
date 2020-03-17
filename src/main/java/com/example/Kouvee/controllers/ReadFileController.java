package com.example.Kouvee.controllers;

import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.services.Impl.FileServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Api
@RestController
@RequestMapping(value = APIConstant.FILE)
public class ReadFileController {
    @Autowired
    FileServiceImpl fileService;

    @GetMapping(value = APIConstant.GET_IMAGE_FILE, produces = MediaType.IMAGE_JPEG_VALUE)
    public @ResponseBody
    byte[] getImageFile(@PathVariable String fileName, @PathVariable String dir) throws IOException {
        return fileService.downloadFile(dir, fileName);
    }

}
