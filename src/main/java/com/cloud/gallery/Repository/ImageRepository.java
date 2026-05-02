package com.cloud.gallery.Repository;

import com.cloud.gallery.Bean.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
