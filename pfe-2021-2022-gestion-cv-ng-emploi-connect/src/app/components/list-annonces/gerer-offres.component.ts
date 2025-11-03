import { Component, OnInit } from '@angular/core';
import { OffreService } from '../../services/offre.service';
import { Offre } from '../../models/offre.model';
import { ActivatedRoute, Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { StorageService } from '../../services/storage.service';

@Component({
  selector: 'app-gerer-offres',
  templateUrl: './gerer-offres.component.html',
  styleUrls: ['./gerer-offres.component.css']
})
export class GererOffresComponent implements OnInit {
  offres: Offre[] = [];
  idrecruteur!: number ;

  pageSize: number = 5; // Initial page size
  currentPage: number = 0; // Initial current page
  totalItems: number = 0; // Total number of items
  totalPages: number = 0; // Add this property


  constructor(private offreService: OffreService, private router:Router,private toastr: ToastrService,private storageService:StorageService,private route: ActivatedRoute
    ) {}

  ngOnInit(): void {
    this.idrecruteur = this.storageService.getUser().id;
    // récupérer les données
    this.fetchData();
  }


  onPageChange(event: any): void {
    // Handle page change events
    this.currentPage = event.pageIndex; // Page index is zero-based
    this.pageSize = event.pageSize;
    this.fetchData();
  }

  fetchData(): void {
    // Create an object to hold the query parameters
    const params = {
      page: this.currentPage,
      size: this.pageSize,
    };

    this.offreService.getOffresByrecruteur(this.idrecruteur,params)
      .subscribe((response: any) => {
        this.offres = response.offres; // Update your data array with the received data
        this.totalItems = response.totalItems;
        this.totalPages = Math.ceil(this.totalItems / this.pageSize); // Calculate the total number of pages

      });
  }


  ajouterOffre() {
    this.router.navigateByUrl('offres/publieroffre');
  }

  supprimerOffre(id: number) {
    this.offreService.deleteOffre(id).subscribe(() => {
      this.fetchData();
      this.toastr.success('Offre supprimée avec succès');
    });
  }

  goToPreviousPage(): void {
    if (this.currentPage > 0) {
      this.currentPage--;
      this.fetchData();
    }
  }

  goToNextPage(): void {
    if (this.currentPage < this.totalPages - 1) {
      this.currentPage++;
      this.fetchData();
    }
  }
}
