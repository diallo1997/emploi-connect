import { Component } from '@angular/core';
import { Offre } from '../../models/offre.model';
import { OffreService } from '../../services/offre.service';
import { Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { StorageService } from '../../services/storage.service';
import { FormControl, NgForm } from '@angular/forms';
import { COMMA, ENTER } from '@angular/cdk/keycodes';
import { MatChipInputEvent } from '@angular/material/chips';

@Component({
  selector: 'app-publier-offre',
  templateUrl: './publier-offre.component.html',
  styleUrls: ['./publier-offre.component.css']
})
export class PublierOffreComponent {
  offre: Offre = new Offre();
  update: boolean = false;
  idRecruteur!: number;

  responsabilites: string[] = [];
  qualifications: string[] = [];
  avantages: string[] = [];

  responsabiliteCtrl = new FormControl();
  qualificationCtrl = new FormControl();
  avantageCtrl = new FormControl();

  readonly separatorKeysCodes: number[] = [ENTER, COMMA];

  constructor(
    private offreService: OffreService,
    private route: Router,
    private toastr: ToastrService,
    private storageService: StorageService
  ) {}

  publierOffre(form: NgForm) {
    if (form.valid && !this.isSalaireNegative()) {
      this.idRecruteur = this.storageService.getUser().id;
      this.offre.datePublication = new Date();
      // Ajouter les listes au modèle d'offre
      this.offre.responsabilites = this.responsabilites;
      this.offre.qualifications = this.qualifications;
      this.offre.avantages = this.avantages;
      // Envoyer les données de l'offre au service d'offre pour la publication
      this.offreService.publierOffre(this.offre, this.idRecruteur).subscribe((response) => {
        console.log(response);
        this.route.navigateByUrl('/annonces');
        this.toastr.success('Offre publiée avec succès');
      });
    }
  }

  isSalaireNegative(): boolean {
    return this.offre.salaire < 0;
  }

  addResponsabilite(event: MatChipInputEvent): void {
    const input = event.input;
    const value = event.value;

    // Add our responsibility
    if ((value || '').trim()) {
      this.responsabilites.push(value.trim());
    }

    // Reset the input value
    if (input) {
      input.value = '';
    }

    this.responsabiliteCtrl.setValue(null);
  }

  removeResponsabilite(responsabilite: string): void {
    const index = this.responsabilites.indexOf(responsabilite);

    if (index >= 0) {
      this.responsabilites.splice(index, 1);
    }
  }

  addQualification(event: MatChipInputEvent): void {
    const input = event.input;
    const value = event.value;

    // Add our qualification
    if ((value || '').trim()) {
      this.qualifications.push(value.trim());
    }

    // Reset the input value
    if (input) {
      input.value = '';
    }

    this.qualificationCtrl.setValue(null);
  }

  removeQualification(qualification: string): void {
    const index = this.qualifications.indexOf(qualification);

    if (index >= 0) {
      this.qualifications.splice(index, 1);
    }
  }

  addAvantage(event: MatChipInputEvent): void {
    const input = event.input;
    const value = event.value;

    // Add our advantage
    if ((value || '').trim()) {
      this.avantages.push(value.trim());
    }

    // Reset the input value
    if (input) {
      input.value = '';
    }

    this.avantageCtrl.setValue(null);
  }

  removeAvantage(avantage: string): void {
    const index = this.avantages.indexOf(avantage);

    if (index >= 0) {
      this.avantages.splice(index, 1);
    }
  }
}
