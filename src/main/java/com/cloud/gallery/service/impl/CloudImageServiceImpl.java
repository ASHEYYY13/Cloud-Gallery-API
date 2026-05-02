package com.cloud.gallery.service.impl;

import com.cloud.gallery.Bean.Image;
import com.cloud.gallery.Repository.ImageRepository;
import com.cloud.gallery.res.ImageRes;
import com.cloud.gallery.service.CloudImageService;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CloudImageServiceImpl implements CloudImageService {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private ImageRepository imageRepository;
    @Override
    public ImageRes uploadFile(MultipartFile file) {
        try {
            Map uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.emptyMap()
            );
            String url = uploadResult.get("secure_url").toString();

            // 🔥 Save to DB
            Image image = new Image();
            image.setImageUrl(url);
            Image saved = imageRepository.save(image);

            ImageRes response=new ImageRes();
            response.setId(saved.getId());
            response.setImageUrl(saved.getImageUrl());

            return  response;

        } catch (Exception e) {
            e.printStackTrace(); // 👈 ADD THIS
            throw new RuntimeException("Image upload failed: " + e.getMessage());
        }
    }

    @Override
    public List<ImageRes> getAllImages() {
        List<Image> images = imageRepository.findAll();

        return images.stream()
                .map(img -> {
                    ImageRes res = new ImageRes();
                    res.setId(img.getId());
                    res.setImageUrl(img.getImageUrl());
                    return res;
                })
                .collect(Collectors.toList());
    }
}
