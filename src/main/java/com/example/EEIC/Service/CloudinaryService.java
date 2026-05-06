package com.example.EEIC.Service;

import com.cloudinary.Cloudinary;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
@AllArgsConstructor
public class CloudinaryService {
    private final Cloudinary cloudinary;

    public String uploadVideo(MultipartFile multipartFile)
    {
        try{
            Map uploadedResult = cloudinary.uploader().upload(multipartFile.getBytes(),Map.of(
                    "resource_type","video"
            ));
            return uploadedResult.get("secure_url").toString();
        }
        catch(Exception e)
        {
            throw new RuntimeException("vedio upload failed",e);
        }
    }
}
