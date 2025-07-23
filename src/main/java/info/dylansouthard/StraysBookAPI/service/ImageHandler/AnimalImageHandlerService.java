package info.dylansouthard.StraysBookAPI.service.ImageHandler;

import info.dylansouthard.StraysBookAPI.service.FileStorage.LocalFileStorageService;
import info.dylansouthard.StraysBookAPI.service.ImageProcessing.AnimalImageProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public class AnimalImageHandlerService implements ImageHandlerService {
    private final AnimalImageProcessingService imageProcessingService;
    public final LocalFileStorageService fileStorageService;

    @Autowired
    public AnimalImageHandlerService(AnimalImageProcessingService imageProcessingService, LocalFileStorageService fileStorageService) {
        this.imageProcessingService = imageProcessingService;
        this.fileStorageService = fileStorageService;
    }

    @Override
    public String handleImageUpload(MultipartFile file) throws IOException {
        byte[] processedImage = imageProcessingService.processImage(file);
        String filename = UUID.randomUUID().toString() + ".jpg";
        return fileStorageService.save(processedImage, filename);
    }
}
