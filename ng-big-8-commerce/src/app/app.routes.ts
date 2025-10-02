import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/pages/login/login.component';
import { MainLayoutComponent } from './layouts/main-layout/main-layout.component';
import { DashboardComponent } from './features/dashboard/pages/dashboard/dashboard.component';
import { ProductListComponent } from './features/product/pages/product-list/product-list.component';
import { authGuard } from './core/guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'dashboard',
    component: MainLayoutComponent,
    canActivateChild: [authGuard],
    children: [
        { path: '', component: DashboardComponent },
        { path: 'product', component: ProductListComponent }
    ]
  },
  { path: '**', redirectTo: '/dashboard' }

];
