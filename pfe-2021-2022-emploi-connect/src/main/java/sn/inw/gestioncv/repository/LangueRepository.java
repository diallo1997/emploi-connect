package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Langue;

import java.util.List;

@Repository
public interface LangueRepository extends JpaRepository<Langue,Long> {
    List<Langue> findLanguesByCvsId (Long CvId);
}
