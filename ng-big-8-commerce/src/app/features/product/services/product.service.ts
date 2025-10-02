import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

export interface Product {
  id: number;
  name: string;
  price: number;
  stock: number;
}

@Injectable({
  providedIn: 'root'
})
export class ProductService {

   private products: Product[] = [
    { id: 1, name: 'Laptop', price: 50000, stock: 10 },
    { id: 2, name: 'Phone', price: 25000, stock: 20 },
    { id: 3, name: 'Headphones', price: 3000, stock: 50 }
  ];

  private productsSubject = new BehaviorSubject<Product[]>(this.products);
  products$ = this.productsSubject.asObservable();

  getProducts() {
    return this.products$;
  }

  addProduct(product: Product) {
    product.id = Date.now();
    this.products.push(product);
    this.productsSubject.next([...this.products]);
  }

  updateProduct(updated: Product) {
    this.products = this.products.map(p => (p.id === updated.id ? updated : p));
    this.productsSubject.next([...this.products]);
  }

  deleteProduct(id: number) {
    this.products = this.products.filter(p => p.id !== id);
    this.productsSubject.next([...this.products]);
  }
}
