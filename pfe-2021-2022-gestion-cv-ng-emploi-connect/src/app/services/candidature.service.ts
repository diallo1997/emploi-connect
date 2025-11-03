// src/app/services/candidature.service.ts
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Candidature } from '../models/candidature.model';

@Injectable({
  providedIn: 'root'
})
export class CandidatureService {
  private apiUrl = 'http://localhost:8080/api/candidatures';

  constructor(private http: HttpClient) { }

  // Méthode pour soumettre une candidature
  soumettreCandidature(userId: number, offreId: number, cvFile: File, lettreFile?: File): Observable<any> {
    const formData: FormData = new FormData();
    formData.append('userId', userId.toString());
    formData.append('offreId', offreId.toString());
    formData.append('cvFile', cvFile);

    if (lettreFile) {
      formData.append('lettreFile', lettreFile);
    }
    return this.http.post(`${this.apiUrl}/submit`, formData);
  }

  postuler(userId: number, offreId: number, cv: string, lettreMotivation: string): Observable<any> {
    const params = { userId: userId.toString(), offreId: offreId.toString() };
    const body = { cv, lettreMotivation };
    return this.http.post(`${this.apiUrl}/postuler`, body, { params });
  }

  getAll(): Observable<Candidature[]> {
    return this.http.get<Candidature[]>(this.apiUrl);
  }

// Méthode pour récupérer les candidatures par offre
getCandidaturesByOffre(offreId: number): Observable<Candidature[]> {
  return this.http.get<Candidature[]>(`${this.apiUrl}/offre/${offreId}`);
}

  getByOffreId(offreId: number): Observable<Candidature[]> {
    return this.http.get<Candidature[]>(`${this.apiUrl}/offre/${offreId}`);
  }

  create(candidature: Candidature): Observable<Candidature> {
    return this.http.post<Candidature>(this.apiUrl, candidature);
  }

  update(id: number, candidature: Candidature): Observable<Candidature> {
    return this.http.put<Candidature>(`${this.apiUrl}/${id}`, candidature);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
