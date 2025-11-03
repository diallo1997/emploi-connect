package sn.inw.gestioncv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.inw.gestioncv.entities.Alerte;
import sn.inw.gestioncv.entities.User;


import java.util.Optional;

@Repository
public interface AlerteRepository extends JpaRepository<Alerte,Long> {
    Optional<Alerte> findByUser(User candidat);
}
