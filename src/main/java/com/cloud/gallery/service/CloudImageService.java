package com.cloud.gallery.service;

import com.cloud.gallery.res.ImageRes;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CloudImageService {
    ImageRes uploadFile(MultipartFile file);

    List<ImageRes> getAllImages();
}
