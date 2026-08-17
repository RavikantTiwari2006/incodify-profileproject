package rkt.org.assessment2.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileService {
    public String uploadPhoto(MultipartFile file, String path, Long userId) throws IOException {

        String pName = file.getOriginalFilename();
        String extension = "";
        if (pName != null && pName.contains(".")) {
            extension = pName.substring(
                    pName.lastIndexOf(".")
            );
        }

        String fileName = userId + extension;
        File f = new File(path);
        if (!f.exists()) {
            f.mkdirs();
        }
        String filePath = path + File.separator + fileName;
        Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING
        );
        return fileName;
    }

}