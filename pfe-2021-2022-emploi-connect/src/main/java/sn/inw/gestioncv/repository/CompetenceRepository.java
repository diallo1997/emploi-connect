package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Competence;

@Repository
public interface CompetenceRepository extends JpaRepository<Competence,Long> {

}
