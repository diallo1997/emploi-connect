package sn.inw.gestioncv.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import sn.inw.gestioncv.entities.Candidature;
import sn.inw.gestioncv.entities.Offre;
import sn.inw.gestioncv.entities.User;
import sn.inw.gestioncv.repository.CandidatureRepository;
import sn.inw.gestioncv.repository.OffreRepository;
import sn.inw.gestioncv.repository.UserRepository;
import java.util.*;

@Service
public class CandidatureService implements CandidatureServiceInterface {

    @Autowired
    private CandidatureRepository candidatureRepository;

    @Autowired
    private OffreRepository offreRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FileStorageService fileStorageService;
    public Candidature soumettreCandidature(Long userId, Long offreId, MultipartFile cvFile, MultipartFile lettreFile) throws Exception {
        Optional<User> user = userRepository.findById(userId);
        Optional<Offre> offre = offreRepository.findById(offreId);

        if (user.isEmpty() || offre.isEmpty()) {
            throw new Exception("Utilisateur ou offre introuvable.");
        }

        // Stocker le CV et la lettre de motivation localement
        String cvFileName = user.get().getId() + "_cv_" + cvFile.getOriginalFilename();
        String cvPath = fileStorageService.saveFile(cvFile, cvFileName);

        String lettrePath = null;
        if (lettreFile != null && !lettreFile.isEmpty()) {
            String lettreFileName = user.get().getId() + "_lettre_" + lettreFile.getOriginalFilename();
            lettrePath = fileStorageService.saveFile(lettreFile, lettreFileName);
        }

        // Créer une nouvelle candidature
        Candidature candidature = new Candidature();
        candidature.setCv(cvPath);
        candidature.setUser(user.get());
        candidature.setLettreDeMotivation(lettrePath);
        candidature.setDateSoumission(new Date());
        candidature.setEtat("En attente");
        candidature.setOffre(offre.get());

        return candidatureRepository.save(candidature);
    }


    public List<Candidature> getCandidaturesByUser(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            return candidatureRepository.findByUser(user.get());
        }
        return Collections.emptyList();
    }

    @Override
    // Méthode pour lister les candidatures pour une offre donnée
    public List<Candidature> getCandidaturesByOffre(Long offreId) throws Exception {
        Optional<Offre> offre = offreRepository.findById(offreId);
        if (offre.isPresent()) {
            return candidatureRepository.findAllByOffre(offre.get());
        } else {
            throw new Exception("Offre introuvable");
        }
    }
}
