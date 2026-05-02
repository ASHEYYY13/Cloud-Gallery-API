package com.cloud.gallery.controller;

import com.cloud.gallery.res.ImageRes;
import com.cloud.gallery.service.CloudImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/images")
public class CloudImageController {

    @Autowired
    private CloudImageService cloudinaryService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {

        ImageRes res = cloudinaryService.uploadFile(file);

        return ResponseEntity.ok().body(res);
    }

    @GetMapping("/all")
    public List<ImageRes> getAllImages() {
        return cloudinaryService.getAllImages();
    }
}
