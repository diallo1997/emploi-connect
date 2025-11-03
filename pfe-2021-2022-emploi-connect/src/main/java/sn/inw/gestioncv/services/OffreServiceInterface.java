package sn.inw.gestioncv.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import sn.inw.gestioncv.entities.Offre;
import sn.inw.gestioncv.entities.User;


import java.util.List;
import java.util.Optional;
public interface OffreServiceInterface {
    Optional<Offre> getOffre(Long id);
    Optional<Offre> findByPosteOrTypeContrat(String poste, String typeContrat);
    Optional<Offre> findByPosteAndTypeContrat(String poste, String typeContrat);
    Optional<Offre> findByPoste(String poste);
    Optional<Offre> findByLieu(String lieu);
    Optional<Offre> findByTypeContrat(String typeContrat);
    List<Offre> getAllOffres();
    Offre publierOffre(Offre offre, User user);
    List<Offre> findFirst6ByOrderByDatePublicationDesc();

    Page<Offre> findAll(Pageable pageable);
    Page<Offre> findByPosteContaining(String title, Pageable pageable);
    Offre updateJobOffer(Offre offre);
    void deleteJobOffer(Long id);
    Page<Offre> findOffresByUser(User user, Pageable pageable);
    //    Page<Offre> rechercherPostes(String poste, String lieu, String typeContrat, String experience, Double minValue, Double maxValue,Pageable pageable);
//    Page<Offre> rechercherOffres(String poste, String lieu, String type, String experience, Double minValue, Double maxValue, Date datePublication, Pageable pageable);

}
