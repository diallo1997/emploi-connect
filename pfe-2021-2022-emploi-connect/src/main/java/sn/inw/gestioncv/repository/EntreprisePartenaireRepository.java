package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.EntreprisePartenaire;

@Repository
public interface EntreprisePartenaireRepository extends JpaRepository<EntreprisePartenaire,Long> {

}
