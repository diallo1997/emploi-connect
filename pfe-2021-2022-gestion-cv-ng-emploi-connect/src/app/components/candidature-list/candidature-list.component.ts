import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Candidature } from 'src/app/models/candidature.model';
import { CandidatureService } from 'src/app/services/candidature.service';

@Component({
  selector: 'app-candidature-list',
  templateUrl: './candidature-list.component.html',
  styleUrls: ['./candidature-list.component.css']
})
export class CandidatureListComponent implements OnInit {
  candidatures: Candidature[] = [];
  offreId!: number;

  constructor(
    private candidatureService: CandidatureService,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    // Get the offer ID from the route
    this.offreId = Number(this.route.snapshot.paramMap.get('offreId'));
    this.loadCandidatures();
  }

  loadCandidatures(): void {
    this.candidatureService.getCandidaturesByOffre(this.offreId).subscribe(
      (data) => {
        this.candidatures = data;

        this.candidatures.forEach(candidature => {
          console.log(candidature.user);
        });


      },
      (error) => {
        console.error('Failed to fetch candidatures:', error);
      }
    );
  }
}
