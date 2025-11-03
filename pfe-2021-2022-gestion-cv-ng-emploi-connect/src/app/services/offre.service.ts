import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Offre } from '../models/offre.model';

@Injectable({
  providedIn: 'root',
})
export class OffreService {
  private apiUrl = 'http://localhost:8080/api/offres'; // Point de terminaison API

  constructor(private http: HttpClient) { }

  rechercherOffres(parametres: any): Observable<any> {
    return this.http.get<any>(this.apiUrl + '/rechercher', { params: parametres });
  }

  getAllOffres(): Observable<Offre[]> {
    return this.http.get<Offre[]>(this.apiUrl);
  }
  getOffresByrecruteur(recruteurId: number, params: any): Observable<Offre[]> {
    return this.http.get<Offre[]>(`${this.apiUrl}/recruteur/${recruteurId}`, { params });
  }


  getLatestJobs(): Observable<any[]> {
    return this.http.get<any[]>(this.apiUrl + '/recents');
  }

  // Ajoutez d'autres méthodes pour les recherches et plus encore

  publierOffre(offre: Offre, recruteurId: number): Observable<any> {
    // Assurez-vous que l'URL est correctement formée
    const url = `${this.apiUrl}/publier?userId=${recruteurId}`;
    // Envoyez l'offre au backend en utilisant une requête HTTP POST
    return this.http.post(url, offre);
  }


  getJobDetails(jobId: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/get/${jobId}`);
  }


  getAll(params: any): Observable<any> {
    return this.http.get<any>(this.apiUrl + '/getAllbyTitle', { params });
  }

  deleteOffre(id: number): Observable<any> {
    const url = `${this.apiUrl}/delete/${id}`;
    return this.http.delete(url);
  }

  editOffre(id: number, offre: Offre): Observable<any> {
    const url = `${this.apiUrl}/edit/${id}`;
    return this.http.put(url, offre);
  }

  getOffre(id: number): Observable<Offre> {
    const url = `${this.apiUrl}/get/${id}`;
    return this.http.get<Offre>(url);
  }
}
