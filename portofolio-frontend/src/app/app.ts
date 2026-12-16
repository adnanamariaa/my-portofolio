import { Component } from '@angular/core';
import { AsyncPipe } from '@angular/common';
import { Observable } from 'rxjs';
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

  constructor(private portfolioService: PortofolioService) {
    this.journey$ = this.portfolioService.getExperiences();
    this.projects$ = this.portfolioService.getProjects();
  }
}