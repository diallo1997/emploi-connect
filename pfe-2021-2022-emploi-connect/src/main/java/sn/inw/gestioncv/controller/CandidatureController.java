package sn.inw.gestioncv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sn.inw.gestioncv.entities.Candidature;
import sn.inw.gestioncv.repository.OffreRepository;
import sn.inw.gestioncv.repository.UserRepository;
import sn.inw.gestioncv.services.CandidatureServiceInterface;

import java.util.List;

@CrossOrigin(origins = "http://localhost:8081", maxAge = 3600, allowCredentials = "true")
@RestController
@RequestMapping("/api/candidatures")
public class CandidatureController {

    @Autowired
    private CandidatureServiceInterface candidatureService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OffreRepository offreRepository;
    @PostMapping("/submit")
    public ResponseEntity<?> soumettreCandidature(
            @RequestParam("userId") Long userId,
            @RequestParam("offreId") Long offreId,
            @RequestParam("cvFile") MultipartFile cvFile,
            @RequestParam(value = "lettreFile", required = false) MultipartFile lettreFile) {
        try {
            Candidature candidature = candidatureService.soumettreCandidature(userId, offreId, cvFile, lettreFile);
            return ResponseEntity.ok(candidature);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }


    // Endpoint pour récupérer les candidatures par offre
    @GetMapping("/offre/{offreId}")
    public ResponseEntity<?> getCandidaturesByOffre(@PathVariable Long offreId) {
        try {
            List<Candidature> candidatures = candidatureService.getCandidaturesByOffre(offreId);
            return ResponseEntity.ok(candidatures);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
