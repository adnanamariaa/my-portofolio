import { Component, Input } from '@angular/core';
import { TechChip } from '../tech-chip/tech-chip';

@Component({
  selector: 'app-card',
  imports: [TechChip],
  templateUrl: './card.html',
  styleUrl: './card.css'
})
export class Card {
  @Input({ required: true }) heading!: string;
  @Input() subtitle = '';
  @Input() period = '';
  @Input() summary = '';
  @Input() technologies: string[] = [];
  @Input() details: string[] = [];

}