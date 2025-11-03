import { Component, OnInit } from '@angular/core';
import { Offre } from '../../models/offre.model';
import { OffreService } from '../../services/offre.service';
import { LabelType, Options } from '@angular-slider/ngx-slider';
import { ToastrService } from 'ngx-toastr';


@Component({
  selector: 'app-offres',
  templateUrl: './offres.component.html',
  styleUrls: ['./offres.component.css'],
})
export class OffresComponent implements OnInit {
  liked: boolean = false;

  jobs: Offre[] = [];
  listeDesElements: Offre[] = []; // La liste complète des emplois

  parametresRecherche: any = {
    poste: '',
    lieu: '',
    type: '',
    experience: '',
    minValue: 0,
    maxValue: 10000,
    datePublication: '',
  };

  pageSize: number = 3; // Initial page size
  currentPage: number = 0; // Initial current page
  totalItems: number = 0; // Total number of items
  totalPages: number = 0; // Add this property

  poste: string = '';
  location: string = '';

  minValue: number = 500;
  maxValue: number = 1000;
  options: Options = {
    floor: 0,
    ceil: 2000,
    translate: (value: number, label: LabelType): string => {
      switch (label) {
        case LabelType.Low:
          return '<b>Min :</b> $' + value;
        case LabelType.High:
          return '<b>Max :</b> $' + value;
        default:
          return '$' + value;
      }
    },
  };

  constructor(private offreService: OffreService, private toast: ToastrService) { }
  ngOnInit(): void {
    this.searchJobs();
  }

  effectuerRecherche() {
    this.jobs = this.listeDesElements.slice(0); // Copiez la liste complète

    if (this.parametresRecherche.poste) {
      this.jobs = this.jobs.filter(element => element.poste.includes(this.parametresRecherche.poste));
    }

    if (this.parametresRecherche.lieu) {
      this.jobs = this.jobs.filter(element => element.localisation.includes(this.parametresRecherche.lieu));
    }

    if (this.parametresRecherche.type) {
      this.jobs = this.jobs.filter(element => element.typeContrat === this.parametresRecherche.type);
    }

    if (this.parametresRecherche.experience) {
      this.jobs = this.jobs.filter(element => element.experience === this.parametresRecherche.experience);
    }

    if (this.parametresRecherche.minValue) {
      this.jobs = this.jobs.filter(element => element.salaire >= this.parametresRecherche.minValue);
    }

    if (this.parametresRecherche.maxValue) {
      this.jobs = this.jobs.filter(element => element.salaire <= this.parametresRecherche.maxValue);
    }

    if (this.parametresRecherche.datePublication) {
      const datePublicationLimite = new Date();
      if (this.parametresRecherche.datePublication === '3') { // Trois jours
        datePublicationLimite.setDate(datePublicationLimite.getDate() - 3);
      } else if (this.parametresRecherche.datePublication === '7') { // Une semaine
        datePublicationLimite.setDate(datePublicationLimite.getDate() - 7);
      } else if (this.parametresRecherche.datePublication === '30') { // Un mois
        datePublicationLimite.setMonth(datePublicationLimite.getMonth() - 1);
      }
      this.jobs = this.jobs.filter(element => new Date(element.datePublication) >= datePublicationLimite);
    }

    if (this.jobs.length === 0) {
      this.toast.warning('Aucun emploi ne correspond à ces critères de recherche.');
    } else {
      this.toast.info('La recherche a retourné ' + this.jobs.length + ' emplois.');
    }
  }

  onPageChange(event: any): void {
    // Handle page change events
    this.currentPage = event.pageIndex; // Page index is zero-based
    this.pageSize = event.pageSize;
    this.searchJobs();
  }

  searchJobs(): void {
    const params = {
      page: this.currentPage,
      size: this.pageSize,
      poste: this.poste, // Set your search criteria here if needed
    };
    this.offreService.getAll(params)
      .subscribe((response: any) => {
        this.listeDesElements = response.offres;
        this.jobs = response.offres;
        this.totalItems = response.totalItems;
        this.totalPages = Math.ceil(this.totalItems / this.pageSize); // Calculate the total number of pages
        if (this.poste) {
          this.toast.info(this.poste)
        }
      });
  }

  goToPreviousPage(): void {
    if (this.currentPage > 0) {
      this.currentPage--;
      this.searchJobs();
    }
  }

  goToNextPage(): void {
    if (this.currentPage < this.totalPages - 1) {
      this.currentPage++;
      this.searchJobs();
    }
  }

  toggleLike(job: any) {
    job.liked = !job.liked;
  }

  getLinkedInShareUrl(job: any): string {
    const url = encodeURIComponent(`https://www.linkedin.com/shareArticle?mini=true&url=https://example.com/offres/${job.id}&title=${job.poste}&summary=${job.organisation}`);
    return url;
  }

}

