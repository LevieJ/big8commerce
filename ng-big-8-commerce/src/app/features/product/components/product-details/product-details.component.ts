import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Product } from '../../services/product.service';

@Component({
  selector: 'app-product-details',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './product-details.component.html',
  styleUrl: './product-details.component.scss'
})
export class ProductDetailsComponent {

  @Output() add = new EventEmitter<Product>();

  newProduct: Product = { id: 0, name: '', price: 0, stock: 0 };

  addProduct() {
    this.add.emit({ ...this.newProduct });
    this.newProduct = { id: 0, name: '', price: 0, stock: 0 };
  }
  
}
