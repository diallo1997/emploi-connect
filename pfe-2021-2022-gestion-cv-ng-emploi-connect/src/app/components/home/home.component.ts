import { Component, OnInit } from '@angular/core';
import { UserService } from '../../services/user.service';
import { Offre } from '../../models/offre.model';
import { OffreService } from '../../services/offre.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {
  content?: string;
  jobs: Offre[] = []; // Initialisation avec un tableau vide pour éviter les erreurs d'undefined
  errorMessage: string = ''; // Pour stocker les messages d'erreur à afficher ou pour le débogage

  constructor(private userService: UserService, private offreService: OffreService) {}

  ngOnInit(): void {
    this.chargerDernieresOffres(); // Chargement des offres d'emploi
  }

  // Récupère les dernières offres d'emploi avec gestion des erreurs
  chargerDernieresOffres(): void {
    this.offreService.getLatestJobs().subscribe({
      next: (data) => {
        if (data) {
          this.jobs = data;
        } else {
          this.errorMessage = 'Aucune offre disponible pour le moment.';
        }
      },
      error: (err) => {
        this.errorMessage = `Erreur lors de la récupération des offres: ${err.message}`;
        console.error(err); // Pour le débogage
      }
    });
  }

}
