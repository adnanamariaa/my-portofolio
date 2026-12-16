import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-timeline-item',
  imports: [],
  templateUrl: './timeline-item.html',
  styleUrl: './timeline-item.css'
})
export class TimelineItem {
  @Input({ required: true }) heading!: string;
  @Input({ required: true }) date!: string;
  @Input() tag = '';
}