package info.dylansouthard.StraysBookAPI.service.ImageHandler;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ImageHandlerService {
    String handleImageUpload(MultipartFile file) throws IOException;
}
