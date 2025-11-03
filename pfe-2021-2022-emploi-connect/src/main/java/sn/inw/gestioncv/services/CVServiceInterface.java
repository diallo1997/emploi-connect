package sn.inw.gestioncv.services;

import sn.inw.gestioncv.entities.Cv;

import java.util.List;

public interface CVServiceInterface {
    List<Cv> getAllCVs();
    Cv getCVById(Long id);
    Cv saveCV(Cv cv);
    void deleteCV(Long id);
    boolean existsById(Long langueId);
    List<Cv> findCvsByLanguesId(Long langueId);

}
