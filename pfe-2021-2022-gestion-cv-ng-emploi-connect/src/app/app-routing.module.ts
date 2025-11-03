import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { RegisterComponent } from './components/register/register.component';
import { HomeComponent } from './components/home/home.component';
import { ProfileComponent } from './components/profile/profile.component';
import { BoardUserComponent } from './components/board-user/board-user.component';
import { BoardAdminComponent } from './components/board-admin/board-admin.component';
import { BoardModeratorComponent } from './components/board-moderator/board-moderator.component';
import { OffresComponent } from './components/rechercher-emploi/offres.component';
import { PublierOffreComponent } from './components/publier-emploi/publier-offre.component';
import { GererOffresComponent } from './components/list-annonces/gerer-offres.component';
import { DetailOffreComponent } from './components/detail-emploi/detail-offre.component';
import { CvUploadComponent } from './components/cv-upload/cv-upload.component';
import { UpdateOffreComponent } from './components/update-offre/update-offre.component';
import { RegisterCandidatComponent } from './components/register-candidat/register-candidat.component';
import { AuthGuard } from './guards/auth.guard';
import { RoleGuard } from './guards/role.guard';
import { CandidatureComponent } from './components/candidature/candidature.component';
import { CandidatureListComponent } from './components/candidature-list/candidature-list.component';

const routes: Routes = [
  { path: 'home', component: HomeComponent, },
  { path: 'register', component: RegisterComponent },
  { path: 'register/candidat', component: RegisterCandidatComponent },
  { path: 'login', component: LoginComponent },
  {
    path: 'profile',
    component: ProfileComponent,
    canActivate: [AuthGuard] // Use the AuthGuard to protect this route
  },
  {
    path: 'candidat', component: BoardUserComponent,
    canActivate: [AuthGuard, RoleGuard],
    data: { expectedRole: 'ROLE_CANDIDAT' }
  },
  {
    path: 'recruteur', component: BoardModeratorComponent,
    canActivate: [AuthGuard, RoleGuard],
    data: { expectedRole: 'ROLE_RECRUTEUR' }
  },
  {
    path: 'admin',
    component: BoardAdminComponent,
    canActivate: [AuthGuard, RoleGuard], // Use both AuthGuard and RoleGuard
    data: { expectedRole: 'ROLE_ADMIN' } // Set the expected role for this route
  },
  {
    path: 'cv/upload', component: CvUploadComponent,
    canActivate: [AuthGuard, RoleGuard],
    data: { expectedRole: 'ROLE_CANDIDAT' }
  },
  {
    path: 'offres/publieroffre', component: PublierOffreComponent,
    canActivate: [AuthGuard, RoleGuard],
    data: { expectedRole: 'ROLE_RECRUTEUR' }
  },
  { path: 'offres/:id', component: DetailOffreComponent },
  { path: 'candidature/:offreId/:userId', component: CandidatureComponent }, // Route pour la soumettre une candidature
  { path: 'candidatures/offre/:offreId', component: CandidatureListComponent }, // Route pour la liste des  candidatures
  {
    path: 'offres/modifieroffre/:id', component: UpdateOffreComponent,
    canActivate: [AuthGuard, RoleGuard],
    data: { expectedRole: 'ROLE_RECRUTEUR' }
  },
  {
    path: 'annonces', component: GererOffresComponent, canActivate: [RoleGuard, AuthGuard],
    data: { expectedRole: 'ROLE_RECRUTEUR' }
  },

  { path: 'offres/:poste/:page/:size', component: OffresComponent },
  { path: 'offres', component: OffresComponent },
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  // Redirect to the login page by default
  // Handle invalid URLs by redirecting to the login page
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule { }
