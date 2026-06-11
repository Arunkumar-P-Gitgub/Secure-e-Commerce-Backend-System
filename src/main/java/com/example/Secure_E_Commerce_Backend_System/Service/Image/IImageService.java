package com.example.Secure_E_Commerce_Backend_System.Service.Image;

import com.example.Secure_E_Commerce_Backend_System.DTO.ImageDto;
import com.example.Secure_E_Commerce_Backend_System.Model.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IImageService {
        Image getImageById(Long id);
        void deleteImageById(Long id);
        List<ImageDto> saveImages(List<MultipartFile> file, Long productId);
        void updateImage(MultipartFile file,Long imageId);
}
