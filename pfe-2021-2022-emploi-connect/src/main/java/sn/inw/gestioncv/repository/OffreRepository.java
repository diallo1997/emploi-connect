package sn.inw.gestioncv.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Offre;
import sn.inw.gestioncv.entities.User;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface OffreRepository extends JpaRepository<Offre, Long> {

    Optional<Offre> findByPosteOrTypeContrat(String poste, String typeContrat);

    Optional<Offre> findByPosteAndTypeContrat(String poste, String typeContrat);

    Optional<Offre> findByPoste(String poste);

    Optional<Offre> findByLocalisation(String lieu);

    Optional<Offre> findByTypeContrat(String typeContrat);

    List<Offre> findFirst6ByOrderByDatePublicationDesc();

    Page<Offre> findAll(Pageable pageable);

    Page<Offre> findByPosteContaining(String title, Pageable pageable);

    Page<Offre> findOffresByUser(User user, Pageable pageable);

}
