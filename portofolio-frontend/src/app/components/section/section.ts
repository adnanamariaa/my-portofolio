import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-section',
  imports: [],
  templateUrl: './section.html',
  styleUrl: './section.css',
  host: {
    '[class.dark]': "theme === 'dark'"
  }
})
export class Section {
  @Input({ required: true }) heading!: string;
  @Input() theme: 'light' | 'dark' = 'light';
}