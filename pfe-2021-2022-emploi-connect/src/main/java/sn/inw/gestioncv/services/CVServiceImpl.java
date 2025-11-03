package sn.inw.gestioncv.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.inw.gestioncv.entities.Cv;
import sn.inw.gestioncv.repository.CvRepository;

import java.util.List;

@Service
public class CVServiceImpl implements CVServiceInterface{
    @Autowired
    private CvRepository cvRepository;

    public List<Cv> getAllCVs() {
        return cvRepository.findAll();
    }

    public Cv getCVById(Long id) {
        return cvRepository.findById(id).orElse(null);
    }

    public Cv saveCV(Cv cv) {
        return cvRepository.save(cv);
    }

    public void deleteCV(Long id) {
        cvRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long langueId) {
        return cvRepository.existsById(langueId);
    }

    @Override
    public List<Cv> findCvsByLanguesId(Long langueId) {
        return cvRepository.findCvsByLanguesId(langueId);
    }
}
