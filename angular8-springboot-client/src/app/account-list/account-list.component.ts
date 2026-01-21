import { Component, OnInit } from '@angular/core';
import { Observable } from 'rxjs';
import { Account } from '../account';
import { AccountService } from '../account.service';

@Component({
  selector: 'app-account-list',
  templateUrl: './account-list.component.html',
  styleUrls: ['./account-list.component.css']
})
export class AccountListComponent implements OnInit {
  accounts: Observable<Account[]>;

  constructor(private accountService: AccountService) { }

  ngOnInit() {
    this.reloadData();
  }

  reloadData() {
    this.accounts = this.accountService.getAccountsList();
  }

  deleteAccount(id: string) {
    this.accountService.deleteAccount(id).subscribe(
      () => this.reloadData(),
      error => console.log(error)
    );
  }

}
