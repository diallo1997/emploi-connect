import { Component, OnInit, inject } from '@angular/core';
import { OffreService } from '../../services/offre.service';
import { ActivatedRoute, Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { Offre } from '../../models/offre.model';
import { FormControl, NgForm, } from '@angular/forms';
import { MatChipInputEvent } from '@angular/material/chips';
import { ENTER, COMMA } from '@angular/cdk/keycodes';

@Component({
  selector: 'app-update-offre',
  templateUrl: './update-offre.component.html',
  styleUrls: ['./update-offre.component.css'],
})
export class UpdateOffreComponent implements OnInit {
  offre: Offre = new Offre();


  responsabilites: string[] = [];
  qualifications: string[] = [];
  avantages: string[] = [];

  responsabiliteCtrl = new FormControl();
  qualificationCtrl = new FormControl();
  avantageCtrl = new FormControl();

  readonly separatorKeysCodes: number[] = [ENTER, COMMA];

  constructor(
    private offreService: OffreService,
    private route: ActivatedRoute,
    private router: Router,
    private toastr: ToastrService,
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.params['id'];
    this.offreService.getOffre(id).subscribe(
      (offre) => {
        this.offre = offre;
        this.responsabilites = offre.responsabilites || [];
        this.qualifications = offre.qualifications || [];
        this.avantages = offre.avantages || [];
      },
      (error) => {
        console.log(error);
      }
    );
  }

  editerOffre(form: NgForm) {
    if (form.valid) {
      this.offre.responsabilites = this.responsabilites;
      this.offreService.editOffre(this.route.snapshot.params['id'], this.offre).subscribe(
        (response) => {
          this.router.navigateByUrl('/annonces');
          this.toastr.success('Offre modifiée avec succès');
        },
        (error) => {
          this.toastr.error('Erreur lors de la modification de l\'offre');
        }
      );
    }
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
