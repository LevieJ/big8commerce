

import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProductTableComponent } from '../../components/product-table/product-table.component';
import { ProductService, Product } from '../../services/product.service';


@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [CommonModule, FormsModule, ProductTableComponent],
  templateUrl: './product-list.component.html',
  styleUrl: './product-list.component.scss'
})
export class ProductListComponent implements OnInit {

  products: Product[] = [];

  constructor(private productService: ProductService) { }

  ngOnInit() {
    this.productService.getProducts().subscribe(data => (this.products = data));
  }

  onUpdateProduct(updatedProduct: Product) {
    this.productService.updateProduct(updatedProduct);
  }

  onDeleteProduct(id: number) {
    this.productService.deleteProduct(id);
  }

  exportCSV() {
    const csvContent =
      'data:text/csv;charset=utf-8,' +
      ['ID,Name,Price,Stock', ...this.products.map(p => `${p.id},${p.name},${p.price},${p.stock}`)].join('\n');

    const link = document.createElement('a');
    link.href = encodeURI(csvContent);
    link.download = 'products.csv';
    link.click();
  }

  exportJSON() {
    const dataStr = 'data:text/json;charset=utf-8,' + encodeURIComponent(JSON.stringify(this.products));
    const link = document.createElement('a');
    link.href = dataStr;
    link.download = 'products.json';
    link.click();
  }
}