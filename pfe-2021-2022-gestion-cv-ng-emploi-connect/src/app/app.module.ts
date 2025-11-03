import { NgModule  } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HttpClientModule } from '@angular/common/http';
import { HomeComponent } from './components/home/home.component';
import { ProfileComponent } from './components/profile/profile.component';
import { BoardAdminComponent } from './components/board-admin/board-admin.component';
import { BoardUserComponent } from './components/board-user/board-user.component';
import { BoardModeratorComponent } from './components/board-moderator/board-moderator.component';
import { ToastrModule } from 'ngx-toastr';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { HeaderComponent } from './components/header/header.component';
import { FooterComponent } from './components/footer/footer.component';
import { MaterialModule } from './modules/material.module';
import { OffresComponent } from './components/rechercher-emploi/offres.component';
import { DetailOffreComponent } from './components/detail-emploi/detail-offre.component';
import { PublierOffreComponent } from './components/publier-emploi/publier-offre.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { GererOffresComponent } from './components/list-annonces/gerer-offres.component';
import { NgxSliderModule } from '@angular-slider/ngx-slider';
import {NgxPaginationModule} from 'ngx-pagination';
import { CvUploadComponent } from './components/cv-upload/cv-upload.component';
import { UpdateOffreComponent } from './components/update-offre/update-offre.component';
import { AuthModule } from './modules/auth.module';
import { CandidatureComponent } from './components/candidature/candidature.component';
import { CandidatureListComponent } from './components/candidature-list/candidature-list.component';


@NgModule({
  declarations: [
    AppComponent,
    HomeComponent,
    ProfileComponent,
    BoardAdminComponent,
    BoardUserComponent,
    BoardModeratorComponent,
    HeaderComponent,
    FooterComponent,
    OffresComponent,
    DetailOffreComponent,
    PublierOffreComponent,
    GererOffresComponent,
    CvUploadComponent,
    UpdateOffreComponent,
    CandidatureComponent,
    CandidatureListComponent,
    ],
  providers: [],
  bootstrap: [AppComponent],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule,
    AuthModule,
    BrowserAnimationsModule,
    ToastrModule.forRoot(),
    NgxSliderModule,
    NgxPaginationModule,
    MaterialModule,  // <-- Ajoutez le module ici
    ReactiveFormsModule
  ],
})
export class AppModule {}
