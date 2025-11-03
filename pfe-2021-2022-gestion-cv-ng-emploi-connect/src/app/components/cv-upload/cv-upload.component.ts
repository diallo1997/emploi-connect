import { Component } from '@angular/core';
import { CvService } from '../../services/cv.service';
import { ToastrService } from 'ngx-toastr';
import { Router } from '@angular/router';

@Component({
  selector: 'app-cv-upload',
  templateUrl: './cv-upload.component.html',
  styleUrls: ['./cv-upload.component.css'],
})
export class CvUploadComponent {
  selectedFile: File | null = null;
  selectedFileName: string = '';


  constructor(private cvService: CvService, private toastr: ToastrService, private router:Router ) {}

  onDragOver(event: DragEvent) {
    event.preventDefault();
    event.stopPropagation();
  }

  onDragLeave(event: DragEvent) {
    event.preventDefault();
    event.stopPropagation();
  }

  onDrop(event: DragEvent) {
    event.preventDefault();
    event.stopPropagation();

    const file = event.dataTransfer?.files[0];
    if (file) {
      this.selectedFileName = file.name;
      // Vous pouvez ajouter ici une logique supplémentaire pour traiter le fichier glissé.
    }
  }

  onFileSelected(event: any) {
    this.selectedFile = event.target.files[0];
    if (this.selectedFile) {
      this.selectedFileName = this.selectedFile.name;
      // Vous pouvez ajouter ici une logique supplémentaire pour traiter le fichier sélectionné.
    } else {
      this.selectedFileName = ''; // Réinitialisez si aucun fichier n'est sélectionné.
    }
  }

  uploadCV() {
    if (this.selectedFile) {
      this.cvService.uploadCV(this.selectedFile).subscribe(
        (response) => {
          console.log('CV téléchargé avec succès', response);
          this.toastr.success('CV téléchargé avec succès');
          this.selectedFileName = '';
        },
        (error) => {
          console.error('Échec du téléchargement du CV', error);
          this.toastr.error('Échec du téléchargement du CV');
        }
      );
    }
  }
}
