package sn.inw.gestioncv.services;

import sn.inw.gestioncv.entities.Candidature;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CandidatureServiceInterface {
    // Méthode pour soumettre une nouvelle candidature
    Candidature soumettreCandidature(Long userId, Long offreId, MultipartFile cvFile, MultipartFile lettreFile) throws Exception;

    // Méthode pour obtenir les candidatures d'un utilisateur donné
    List<Candidature> getCandidaturesByUser(Long userId);

    // Méthode pour obtenir toutes les candidatures pour une offre spécifique
    List<Candidature> getCandidaturesByOffre(Long offreId) throws Exception;
}
