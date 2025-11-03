package sn.inw.gestioncv.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class FileStorageInitializer implements ApplicationRunner {

    private static final String UPLOAD_DIR = "uploads";

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // Créez le répertoire de stockage s'il n'existe pas
        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }
    }
}
