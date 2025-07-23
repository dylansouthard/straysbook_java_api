package info.dylansouthard.StraysBookAPI.util.helpers;

import org.springframework.web.multipart.MultipartFile;

public class FileUtils {
    public static String getFileExtension(MultipartFile file) {

    }

    public static String getFileExtension(String filename){
        return filename.contains(".") ? filename.substring(filename.lastIndexOf(".") + 1) : filename;
    }
}
