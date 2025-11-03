import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';  // Import to get route parameters
import { Toast, ToastrService } from 'ngx-toastr';
import { CandidatureService } from 'src/app/services/candidature.service';
import { StorageService } from 'src/app/services/storage.service';

@Component({
  selector: 'app-candidature',
  templateUrl: './candidature.component.html',
  styleUrls: ['./candidature.component.css']
})
export class CandidatureComponent implements OnInit {
  selectedCvFile!: File;      // File object for the CV
  selectedLettreFile?: File;  // Optional File object for the cover letter
  userId!: number;            // User ID
  offreId!: number;           // Offer ID

  constructor(
    private candidatureService: CandidatureService,
    private storageService: StorageService,
    private toast: ToastrService,
    private route: ActivatedRoute  // ActivatedRoute to get parameters from the route
  ) {}

  ngOnInit(): void {
    // Get the user ID from the storage service
    const user = this.storageService.getUser();
    if (user) {
      this.userId = user.id;
    }

    // Get the offreId from the route parameters
    this.offreId = Number(this.route.snapshot.paramMap.get('offreId'));
  }

  // Handle CV file selection
  onCvFileSelected(event: any): void {
    this.selectedCvFile = event.target.files[0];
  }

  // Handle Cover letter file selection (optional)
  onLettreFileSelected(event: any): void {
    this.selectedLettreFile = event.target.files[0];
  }

  // Submit the application
  soumettreCandidature(): void {
    if (!this.selectedCvFile) {
      this.toast.info("Veuillez sélectionner un CV.")
      return;
    }


    // Call the service to submit the application
    this.candidatureService.soumettreCandidature(this.userId, this.offreId, this.selectedCvFile, this.selectedLettreFile)
      .subscribe(
        response => {
          console.log('Candidature soumise avec succès', response);
          this.toast.success("Candidature soumise avec succès !")
        },
        error => {
          console.error('Erreur lors de la soumission de la candidature', error);
          this.toast.error("Erreur lors de la soumission.")
        }
      );
  }
}
