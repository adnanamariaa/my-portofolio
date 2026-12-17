import { Component, signal } from '@angular/core';
import { catchError, EMPTY, Observable } from 'rxjs';
import { AsyncPipe } from '@angular/common';
import { Experience } from './models/experience';
import { Project } from './models/project';
import { PortofolioService } from './services/portofolio.service';
import { Card } from './components/card/card';
import { TimelineItem } from './components/timeline-item/timeline-item';
import { Section } from './components/section/section';

@Component({
  selector: 'app-root',
  imports: [AsyncPipe, Card, TimelineItem, Section],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {

  journey$: Observable<Experience[]>;
  projects$: Observable<Project[]>;
  loadFailed = signal(false);

  constructor(private portfolioService: PortofolioService) {
    this.journey$ = this.portfolioService.getExperiences().pipe(
      catchError(() => this.handleError())
    );
    this.projects$ = this.portfolioService.getProjects().pipe(
      catchError(() => this.handleError())
    );
  }

  private handleError(): Observable<never> {
    this.loadFailed.set(true);
    return EMPTY;
  }
}
