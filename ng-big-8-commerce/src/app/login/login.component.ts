import { Component } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../auth/auth.service';
import { inject } from '@angular/core';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ ReactiveFormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss'
})

export class LoginComponent {
//     username: string = '';
//     password: string = '';

    authService = inject(AuthService);
    router = inject(Router);

//     onLogin() {
//         console.log('Username: ', this.username);
//         console.log('Password: ', this.password);
//     }

    onSubmit(){
        if(this.loginForm.valid){
          console.log(this.loginForm.value);
          this.authService.login(this.loginForm.value)
          .subscribe((data: any) => {
            if(this.authService.isLoggedIn()){
              this.router.navigate(['/admin']);
            }
            console.log(data);
          });
        }
    }

    protected loginForm = new FormGroup({
        username: new FormControl('', [Validators.required]),
        password: new FormControl('', [Validators.required])
    })

}
