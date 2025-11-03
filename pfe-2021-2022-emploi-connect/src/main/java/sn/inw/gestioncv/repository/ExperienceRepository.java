package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Experience;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience,Long> {

}
