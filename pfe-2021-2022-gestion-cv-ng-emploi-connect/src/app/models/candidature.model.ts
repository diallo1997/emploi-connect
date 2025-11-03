import { Offre } from "./offre.model";
import { User } from "./user.model";

// src/app/models/candidature.model.ts
export class Candidature {
  id!: number;
  cv!: string;
  lettreDeMotivation!: string;
  dateSoumission!: Date;
  etat!: string;
  user!: User;
  offre!: Offre;
}

