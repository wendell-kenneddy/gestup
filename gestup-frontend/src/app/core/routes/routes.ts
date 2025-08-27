import { Routes } from '@angular/router';
import { SignupComponent } from '../../modules/auth/components/signup/signup.component';
import { SignInComponent } from '../../modules/auth/components/login/signin.component';

export const routes: Routes = [
  {
    path: '',
    title: 'Gestup | Sign in',
    component: SignInComponent,
  },
  {
    path: 'auth/signup',
    title: 'Gestup | Sign up',
    component: SignupComponent,
  },
];
