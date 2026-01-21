import { Component, OnInit } from '@angular/core';
import { Account } from '../account';
import { AccountService } from '../account.service';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-update-account',
  templateUrl: './update-account.component.html',
  styleUrls: ['./update-account.component.css']
})
export class UpdateAccountComponent implements OnInit {
  id: string;
  account: Account;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private accountService: AccountService
  ) { }

  ngOnInit() {
    this.account = new Account();

    this.id = this.route.snapshot.params['id'];

    this.accountService.getAccount(this.id)
      .subscribe(
        data => {
          this.account = data;
        },
        error => console.log(error)
      );
  }

  updateAccount() {
    this.accountService.updateAccount(this.id, this.account)
      .subscribe(
        () => {
          this.account = new Account();
          this.gotoList();
        },
        error => console.log(error)
      );
  }

  onSubmit() {
    this.updateAccount();
  }

  gotoList() {
    this.router.navigate(['/accounts']);
  }
}
