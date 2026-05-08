package com.scm.services.implemention;

import java.io.IOException;

import java.util.Map;

import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.scm.helpers.AppConstants;

import com.scm.services.ImageService;

@Service
public class ImageServiceImpl implements ImageService {

    private Cloudinary cloudinary;

    public ImageServiceImpl(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    @Override

public String uploadImage(MultipartFile contactImage, String filename) {

    try {

        Map uploadResult = cloudinary.uploader().upload(

                contactImage.getBytes(),

                ObjectUtils.asMap(

                        "public_id", filename,

                        "resource_type", "auto"

                )

        );

        // direct secure URL bhi le sakte ho

        return uploadResult.get("secure_url").toString();

    } catch (IOException e) {

        e.printStackTrace();

        return null;

    }

}

        

    

    @Override
    public String getUrlFromPublicId(String publicId) {

        return cloudinary
                .url()
                .transformation(
                        new Transformation<>()
                                .width(AppConstants.CONTACT_IMAGE_WIDTH)
                                .height(AppConstants.CONTACT_IMAGE_HEIGHT)
                                .crop(AppConstants.CONTACT_IMAGE_CROP))
                .generate(publicId);

    }

}

