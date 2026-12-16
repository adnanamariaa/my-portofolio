package com.adnana.portofolio.config;

import com.adnana.portofolio.model.Experience;
import com.adnana.portofolio.model.ExperienceType;
import com.adnana.portofolio.model.Project;
import com.adnana.portofolio.repository.ExperienceRepository;
import com.adnana.portofolio.repository.ProjectRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ExperienceRepository experienceRepository;
    private final ProjectRepository projectRepository;

    public DataLoader(ExperienceRepository experienceRepository,
                      ProjectRepository projectRepository) {
        this.experienceRepository = experienceRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    public void run(String... args) {
        loadExperiences();
        loadProjects();
    }

    private void loadExperiences() {
        Experience highSchool = new Experience(
                ExperienceType.EDUCATION,
                "\"Fratii Buzesti\" National College",
                "Mathematics-Informatics",
                "Craiova, Romania",
                "Sep 2020 – Jun 2024",
                LocalDate.of(2020, 9, 1),
                "",
                List.of(),
                List.of()
        );

        Experience faculty = new Experience(
                ExperienceType.EDUCATION,
                "Faculty of Cybernetics, Statistics and Economic Informatics, ASE",
                "Bachelor's in Economic Informatics",
                "Bucharest, Romania",
                "Oct 2024 – Jul 2027",
                LocalDate.of(2024, 10, 1),
                "Where I'm learning the full picture: databases, OOP, and how software serves a business.",
                List.of(),
                List.of()
        );

        Experience sisc = new Experience(
                ExperienceType.VOLUNTEERING,
                "SiSC – Tap That Job",
                "Volunteer",
                "Bucharest, Romania",
                "Nov 2024 – Nov 2025",
                LocalDate.of(2024, 11, 1),
                "My first team outside of classes, and the place where I found a mentor I still talk to.",
                List.of("Teamwork"),
                List.of(
                        "Tap That Job is a SiSC project where Cybernetics students attend courses held by partner companies and get their mandatory internship recognized.",
                        "Worked in the team that updated the content of the project website (ttj.sisc.ro) for the new edition, coordinating tasks on Discord.",
                        "Took part in community activities with other students, such as Secret Santa and team-building events."
                )
        );

        Experience starbucks = new Experience(
                ExperienceType.WORK,
                "Starbucks",
                "Barista",
                "Bucharest, Romania",
                "Jun 2025 – Jun 2026",
                LocalDate.of(2025, 6, 1),
                "Not a tech job, but the one that pulled me out of my introvert shell and taught me to juggle work and university.",
                List.of("Teamwork", "Time management"),
                List.of()
        );

        Experience ideologiq = new Experience(
                ExperienceType.WORK,
                "IdeologIQ",
                "Frontend Developer Intern (university internship)",
                "Bucharest, Romania",
                "Jun 2025 – Aug 2025",
                LocalDate.of(2025, 6, 16),
                "My first developer role, where I built a website from scratch using only the fundamentals.",
                List.of("HTML5", "CSS3", "JavaScript"),
                List.of(
                        "Built the entire frontend of a client website for a handball academy, every page from scratch, together with another intern.",
                        "Before starting, asked the team which framework they used, so we could work the way they did. They used plain HTML, CSS and JavaScript, so we did too.",
                        "Worked directly with the fundamentals: semantic HTML, responsive layouts with Flexbox and Grid, a mobile-first approach and interactivity in vanilla JavaScript."
                )
        );

        Experience technebula = new Experience(
                ExperienceType.WORK,
                "Technebula",
                "Angular Developer Intern",
                "Bucharest, Romania",
                "Jun 2026 – Sep 2026",
                LocalDate.of(2026, 6, 1),
                "Where I learned how a professional team works, from branch to pull request to review, and why consistency and documentation matter in a big app.",
                List.of("Angular", "TypeScript", "Storybook", "Git"),
                List.of(
                        "Started with a month of intensive training in Angular.",
                        "Refactored an enterprise application for spot-market trading (tables, forms, modals, document upload) to use the shared components and directives the company had built since.",
                        "Owned the documentation of 40+ reusable components in Storybook, writing stories for every state: default, disabled, loading and error.",
                        "By testing those states systematically, found defects in some components that were hard to reach in the app itself."
                )
        );

        experienceRepository.saveAll(List.of(highSchool, faculty, sisc, starbucks, ideologiq, technebula));
    }

    private void loadProjects() {

        Project cafeCore = new Project(
                "Cafe Management System",
                "cafe-core",
                "A cafe management system on Oracle Database, where the business rules live in the database itself.",
                List.of("Oracle SQL", "PL/SQL"),
                List.of(
                        "Designed the database for a cafe: the menu, sales tracked at receipt level, and fixed and variable expenses.",
                        "Wrote the PL/SQL layer: functions and procedures grouped in a package.",
                        "Added triggers that validate data automatically. For example, you can't sell an inactive product or set a price above its category's limit."
                )
        );

        Project jobRadar = new Project(
                "Job Radar",
                "job-radar",
                "A personal automation that replaced my daily job-board checks with one Discord message: new internships and junior roles, scored against my profile.",
                List.of("Make", "REST APIs", "JSON"),
                List.of(
                        "Runs in Make every weekday at 5 PM and collects jobs from three sources: eJobs and Jobicy through their JSON APIs, and hipo.ro, which has no API, by extracting jobs from the HTML page with a regex.",
                        "Keeps only new jobs: between runs it stores the time of the last run and the hipo.ro IDs already sent, then filters by level, location and title.",
                        "Sends what's left to Gemini in a single request, together with my profile and 0-10 scoring rules.",
                        "Posts every job scored 7 or higher to Discord, with the score, a short reason and the link.",
                        "None of the sources were documented: I figured out the eJobs API from DevTools and its error messages."
                )
        );

        projectRepository.saveAll(List.of(cafeCore, jobRadar));
    }
}