

import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Product } from '../../services/product.service';


@Component({
  selector: 'app-product-table',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './product-table.component.html',
  styleUrl: './product-table.component.scss'
})
export class ProductTableComponent {
  @Input() products: Product[] = [];

  @Output() update = new EventEmitter<Product>();
  @Output() delete = new EventEmitter<number>();

  selectedProduct: Product | null = null;

  editProduct(product: Product) {
    this.selectedProduct = { ...product };
  }

  updateProduct() {
    if (this.selectedProduct) {
      this.update.emit(this.selectedProduct);
      this.selectedProduct = null;
    }
  }

  deleteProduct(id: number) {
    this.delete.emit(id);
  
  }

}