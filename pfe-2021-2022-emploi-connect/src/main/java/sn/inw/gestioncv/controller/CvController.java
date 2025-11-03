package sn.inw.gestioncv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sn.inw.gestioncv.entities.Cv;
import sn.inw.gestioncv.services.CVServiceInterface;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:8081", maxAge = 3600, allowCredentials = "true")
@RestController
@RequestMapping("/api/cv")
public class CvController {
    @Value("${upload.dir}")
    private String uploadDir;
    @Autowired
    private CVServiceInterface cvServiceInterface;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadCV(@RequestParam("file") MultipartFile file) {
        try {
            // Générez un nom de fichier unique pour éviter les conflits
            String fileName = UUID.randomUUID() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
            Path uploadPath = Paths.get(uploadDir);

            // Vérifiez si le répertoire de stockage existe, sinon créez-le
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            // Enregistrez le fichier dans le répertoire de stockage
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath);
            // Enregistrez les informations du CV en base de données
            Cv cv = new Cv();
            cv.setNom(fileName); // Stockez le nom du fichier dans la base de données
            cv.setTaille(file.getSize());
            // Enregistrez le CV en base de données (vous devez implémenter CVService.saveCV)
            cvServiceInterface.saveCV(cv);
            return ResponseEntity.ok("CV uploadé avec succès.");
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Échec de l'upload du CV : " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cv> getCvById(@PathVariable Long id) {
        Cv cv = cvServiceInterface.getCVById(id);
        if (cv != null) {
            return new ResponseEntity<>(cv, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
