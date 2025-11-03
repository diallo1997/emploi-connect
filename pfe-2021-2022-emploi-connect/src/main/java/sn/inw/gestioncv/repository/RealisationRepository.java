package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Realisation;


@Repository
public interface RealisationRepository extends JpaRepository<Realisation,Long> {

}
