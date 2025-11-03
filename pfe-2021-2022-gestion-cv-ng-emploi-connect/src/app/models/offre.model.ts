export class Offre {
  id!: number;
  poste!: string;
  organisation!: string;
  typeContrat!: string;
  localisation!: string;
  experience!: string;
  description!: string;
  datePublication!: Date;
  dateLimite!: Date;
  nombrePostesVacants!: number;
  salaire!: number;
  imageUrl!: string;
  liked: boolean = false;
  responsabilites: string[] = [];
  qualifications: string[] = [];
  avantages: string[] = [];

  constructor(init?: Partial<Offre>) {
    Object.assign(this, init);
  }
}
