package sn.inw.gestioncv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.inw.gestioncv.entities.Offre;
import sn.inw.gestioncv.entities.User;
import sn.inw.gestioncv.repository.UserRepository;
import sn.inw.gestioncv.services.OffreServiceInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "http://localhost:8081", maxAge = 3600, allowCredentials = "true")
@RestController
@RequestMapping("/api/offres")
public class OffreController {
    private final OffreServiceInterface offreServiceInterface;
    @Autowired
    UserRepository userRepository;
    @Autowired
    public OffreController(OffreServiceInterface offreServiceInterface) {
        this.offreServiceInterface = offreServiceInterface;
    }
    //    ################ PUBLIC #########################

    @GetMapping("/get/{id}")
    public Offre getJobDetails(@PathVariable Long id) {
        return offreServiceInterface.getOffre(id).orElseThrow(() -> new ResourceNotFoundException("Emploi introuvable avec l'identifiant " + id));
    }
    //    ################ RECRUTEUR #########################
    @PostMapping("/publier")
    public ResponseEntity<Offre> publierOffre(@RequestBody Offre offre, @RequestParam Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            Offre savedOffre = offreServiceInterface.publierOffre(offre, user);
            return ResponseEntity.ok(savedOffre);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }


    //recuperer les offres publier par un recruteur
    @GetMapping("/recruteur/{IdUser}")
    public ResponseEntity<Map<String, Object>> getOffresByRecruteur(@PathVariable Long IdUser, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size) {
        Pageable pageable = PageRequest.of(page, size);
        User user = userRepository.findById(IdUser).orElse(null);
        Page<Offre> pageOffres = offreServiceInterface.findOffresByUser(user, pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("offres", pageOffres.getContent());
        response.put("currentPage", pageOffres.getNumber());
        response.put("totalItems", pageOffres.getTotalElements());
        response.put("totalPages", pageOffres.getTotalPages());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @GetMapping("/recents")
    public ResponseEntity<List<Offre>> getDixDernieresOffres() {
        List<Offre> offres = offreServiceInterface.findFirst6ByOrderByDatePublicationDesc();
        return ResponseEntity.ok(offres);
    }
    @GetMapping("/getAllbyTitle")
    public ResponseEntity<Map<String, Object>> getAllTutorials(@RequestParam(required = false) String poste, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size) {
        try {
            List<Offre> offres = new ArrayList<Offre>();
            Pageable paging = PageRequest.of(page, size);
            Page<Offre> pageOffres;
            if (poste == null) pageOffres = offreServiceInterface.findAll(paging);
            else pageOffres = offreServiceInterface.findByPosteContaining(poste, paging);

            Map<String, Object> response = new HashMap<>();
            response.put("offres", pageOffres.getContent());
            response.put("currentPage", pageOffres.getNumber());
            response.put("totalItems", pageOffres.getTotalElements());
            response.put("totalPages", pageOffres.getTotalPages());

            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Offre> updateJobOffer(@PathVariable Long id, @RequestBody Offre updatedOffre) {
        return offreServiceInterface.getOffre(id)
                .map(existingOffre -> {
                    Offre updatedOffer = offreServiceInterface.updateJobOffer(updatedOffre);
                    return ResponseEntity.ok(updatedOffer);
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteJobOffer(@PathVariable Long id) {
        return offreServiceInterface.getOffre(id)
                .map(existingOffre -> {
                    offreServiceInterface.deleteJobOffer(id);
                    return ResponseEntity.noContent().build();
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }

}