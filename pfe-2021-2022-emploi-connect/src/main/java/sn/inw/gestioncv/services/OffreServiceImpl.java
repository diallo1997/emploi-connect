package sn.inw.gestioncv.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import sn.inw.gestioncv.entities.Offre;
import sn.inw.gestioncv.entities.User;
import sn.inw.gestioncv.repository.OffreRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class OffreServiceImpl implements OffreServiceInterface {
    private final OffreRepository offreRepository;
    @Autowired
    public OffreServiceImpl(OffreRepository offreRepository) {
        this.offreRepository = offreRepository;
    }
    public Page<Offre> findOffresByUser(User user, Pageable pageable) {
        return offreRepository.findOffresByUser(user, pageable);
    }
    @Override
    public Optional<Offre> getOffre(Long id) {
        return offreRepository.findById(id);
    }
    @Override
    public Optional<Offre> findByPosteOrTypeContrat(String poste, String typeContrat) {
        return offreRepository.findByPosteOrTypeContrat(poste, typeContrat);
    }
    @Override
    public Optional<Offre> findByPosteAndTypeContrat(String poste, String typeContrat) {
        return offreRepository.findByPosteAndTypeContrat(poste, typeContrat);
    }
    @Override
    public Optional<Offre> findByPoste(String poste) {
        return offreRepository.findByPoste(poste);
    }

    @Override
    public Optional<Offre> findByLieu(String lieu) {
        return offreRepository.findByLocalisation(lieu);
    }

    @Override
    public Optional<Offre> findByTypeContrat(String typeContrat) {
        return offreRepository.findByTypeContrat(typeContrat);
    }
    @Override
    public List<Offre> getAllOffres() {
        return offreRepository.findAll();
    }

    public Offre publierOffre(Offre offre,User user) {
        if (offre.getDatePublication().after(offre.getDateLimite())) {
            throw new IllegalArgumentException("La date de publication doit être antérieure à la date limite.");
        }
        if (offre.getDatePublication() == null) {
            offre.setDatePublication(new Date());
        }
        offre.setUser(user);
        return offreRepository.save(offre);
    }

    @Override
    public List<Offre> findFirst6ByOrderByDatePublicationDesc() {
        return offreRepository.findFirst6ByOrderByDatePublicationDesc();
    }


    @Override
    public Page<Offre> findAll(Pageable pageable) {
        return offreRepository.findAll(pageable);
    }
    @Override
    public Page<Offre> findByPosteContaining(String title, Pageable pageable) {
        return offreRepository.findByPosteContaining(title,pageable);
    }
    //a modiefier demain appeller la methode publier
    @Override
    public Offre updateJobOffer(Offre offre) {
        if (offre.getId() == null) {
            // Handle invalid update request
            return null;
        }
        // Fetch the current offer from the database
        Optional<Offre> currentOfferOptional = offreRepository.findById(offre.getId());
        if (currentOfferOptional.isPresent()) {
            Offre currentOffer = currentOfferOptional.get();

            // Update the fields that can be changed
            currentOffer.setPoste(offre.getPoste());
            currentOffer.setOrganisation(offre.getOrganisation());
            currentOffer.setLocalisation(offre.getLocalisation());
            currentOffer.setTypeContrat(offre.getTypeContrat());
            currentOffer.setExperience(offre.getExperience());
            currentOffer.setSalaire(offre.getSalaire());
            currentOffer.setDateLimite(offre.getDateLimite());
            currentOffer.setDescription(offre.getDescription());
            currentOffer.setNombrePostesVacants(offre.getNombrePostesVacants());
            currentOffer.setImageUrl(offre.getImageUrl());
            currentOffer.setAvantages(offre.getAvantages());
            currentOffer.setQualifications(offre.getQualifications());
            currentOffer.setResponsabilites(offre.getResponsabilites());
            // Save the updated offer
            return offreRepository.save(currentOffer);

        } else {
            // Handle case where the offer does not exist
            return null;
        }
    }


    @Override
    public void deleteJobOffer(Long id) {
        offreRepository.deleteById(id);
    }

    //
//    @Override
//    public Page<Offre> rechercherOffres(String poste, String lieu, String type, String experience, Double minValue, Double maxValue, Date datePublication, Pageable pageable) {
//        return offreRepository.rechercherPostes(poste, lieu, type, experience, minValue, maxValue, datePublication, pageable);
//    }
}
