import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-tech-chip',
  imports: [],
  templateUrl: './tech-chip.html',
  styleUrl: './tech-chip.css'
})
export class TechChip {
  @Input({ required: true }) name!: string;
}