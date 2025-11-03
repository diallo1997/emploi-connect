package sn.inw.gestioncv.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
@Service
public class FileStorageService {

    @Value("${upload.dir}")
    private String uploadDir;

    private String uploadDirCandidatures;

    @PostConstruct
    public void init() {
        // Initialiser le chemin complet pour stocker les candidatures
        this.uploadDirCandidatures = uploadDir + "/candidatures/";

        // Création du répertoire s'il n'existe pas
        File directory = new File(uploadDirCandidatures);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    public String saveFile(MultipartFile file, String fileName) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Le fichier est vide ou null.");
        }

        // Assurez-vous que le chemin uploadDirCandidatures est correctement configuré
        String filePath = uploadDirCandidatures + fileName;
        System.out.println("Chemin du fichier : " + filePath);

        File dest = new File(filePath);

        // Essayez d'écrire le fichier sur le disque
        try {
            file.transferTo(dest);
            System.out.println("Fichier enregistré avec succès à : " + filePath);
        } catch (IOException e) {
            System.out.println("Erreur lors de l'enregistrement du fichier : " + e.getMessage());
            throw e;
        }

        // Retourner le chemin du fichier
        return filePath;
    }

}
