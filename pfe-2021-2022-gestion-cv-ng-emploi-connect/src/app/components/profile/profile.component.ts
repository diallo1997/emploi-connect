import { Component, OnInit } from '@angular/core';
import { StorageService } from '../../services/storage.service';
import { User } from '../../models/user.model';

@Component({
  selector: 'app-profile',
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css'],
})
export class ProfileComponent implements OnInit {
  currentUser: any = new User();
  constructor(
    private storageService: StorageService,
  ) {}

  ngOnInit(): void {
    // this.currentUser = JSON.parse(this.storageService.getUser());
    this.currentUser = this.storageService.getUser();
    console.log(this.currentUser);
  }
}
