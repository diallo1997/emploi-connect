import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { OffreService } from '../../services/offre.service';
import { StorageService } from '../../services/storage.service';
import { User } from '../../models/user.model';
import { CandidatureService } from 'src/app/services/candidature.service';

@Component({
  selector: 'app-detail-offre',
  templateUrl: './detail-offre.component.html',
  styleUrls: ['./detail-offre.component.css']
})
export class DetailOffreComponent implements OnInit{

  jobId!: number;
  jobDetails: any;
  user:User=new User();
  userId!:number
  cv!: string;
  lettreMotivation!: string;

  constructor(private route: ActivatedRoute, private jobService: OffreService,private storageService:StorageService, private candidatureService: CandidatureService) {}

  ngOnInit(): void {
    this.user = this.storageService.getUser();
    this.userId=this.storageService.getUser().id;
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam !== null) {
      this.jobId = +idParam; // Convertit l'ID de l'emploi en nombre
    }
    this.getJobDetails();
  }

  getJobDetails(): void {
    this.jobService.getJobDetails(this.jobId).subscribe((data) => {
      this.jobDetails = data;
      console.log(this.jobDetails)
    });
  }
}
