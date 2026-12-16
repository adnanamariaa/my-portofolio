import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { Experience } from "../models/experience";
import { Project } from "../models/project";

@Injectable({providedIn: 'root'})
export class PortofolioService{

    private readonly apiUrl = 'http://localhost:8080/api';

    constructor(private http: HttpClient){}

    getExperiences(): Observable<Experience[]>{
        return this.http.get<Experience[]>(`${this.apiUrl}/experiences`)
    }

    getProjects(): Observable<Project[]> {
        return this.http.get<Project[]>(`${this.apiUrl}/projects`);
    }

}