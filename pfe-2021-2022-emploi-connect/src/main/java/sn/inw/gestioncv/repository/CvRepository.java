package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Cv;
import sn.inw.gestioncv.entities.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface CvRepository extends JpaRepository<Cv,Long> {
    Optional<Cv> findByUser(User candidat);
    List<Cv> findCvsByLanguesId (Long langueId);
}
