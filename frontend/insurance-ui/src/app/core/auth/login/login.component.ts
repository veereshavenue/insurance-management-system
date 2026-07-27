import { Component } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {

  loginForm!: FormGroup;
  message: string = '';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService
  ) {}

  ngOnInit() {

    this.loginForm = this.fb.group({
      email: [
        '',
        [
          Validators.required,
          Validators.email
        ]
      ],
      password: [
        '',
        Validators.required
      ]
    });

  }

  login() {

    if (this.loginForm.valid) {

      this.authService.login(this.loginForm.value)
        .subscribe({

          next: (response) => {

            console.log("Login Successful", response);

            this.message = "Logged in successful";

          },

          error: (error) => {

            console.log("Login failed", error);

            this.message = "Invalid username or password";

          }

        });

    }

  }
}