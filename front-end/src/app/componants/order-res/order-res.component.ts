import { Component, OnInit } from '@angular/core';
import {ActivatedRoute, Router} from '@angular/router';

@Component({
  selector: 'app-order-res',
  templateUrl: './order-res.component.html',
  styleUrls: ['./order-res.component.css']
})
export class OrderResComponent implements OnInit {

  code = '';
  totalPrice = '';
  totalNumber = '';

  constructor(private activatedRoute: ActivatedRoute, private router: Router) { }

  ngOnInit(): void {
    this.code = this.activatedRoute.snapshot.paramMap.get("code") || '';
    this.totalNumber = this.activatedRoute.snapshot.paramMap.get("size") || '';
    this.totalPrice = this.activatedRoute.snapshot.paramMap.get("price") || '';

    console.log("Order Data:", this.code, this.totalNumber, this.totalPrice);

    if (this.code === '') {
      this.router.navigateByUrl("/products");
    }

    this.code = this.activatedRoute.snapshot.paramMap.get('code')!;
    this.totalNumber = this.activatedRoute.snapshot.paramMap.get('size')!;
    this.totalPrice = this.activatedRoute.snapshot.paramMap.get('price')!;
  }

}
