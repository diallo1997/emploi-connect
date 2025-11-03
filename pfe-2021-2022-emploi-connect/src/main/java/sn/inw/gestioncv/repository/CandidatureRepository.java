package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Candidature;
import sn.inw.gestioncv.entities.Offre;
import sn.inw.gestioncv.entities.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface CandidatureRepository extends JpaRepository<Candidature,Long> {

    List<Candidature> findByUser(User candidat);
    Optional<Candidature> findByOffre(Offre offre);

    // Nouvelle méthode pour récupérer les candidatures par offre
    List<Candidature> findAllByOffre(Offre offre);
}
