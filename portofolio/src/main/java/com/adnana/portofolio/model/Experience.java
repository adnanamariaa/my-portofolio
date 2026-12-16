package com.adnana.portofolio.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//entitatea = tabelul, clasa asta defineste o entitate, care descrie cum arata o experienta, spring face din ea un tabel
@Entity
public class Experience {

    //id e cheia primara care identifica unic fiecare rand, valoarea o genereaza baza de date
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //salveaza tipul ca text "WORK", nu ca numar cum ar fi by default la enum
    @Enumerated(EnumType.STRING)
    private ExperienceType type;

    //campuri simple, care devin cate o coloana in tabel
    private String organization;
    private String role;
    private String location;
    private String period;
    private LocalDate startDate;

    @Column(length = 500)
    private String summary;

    //O listă nu încape într-o singură celulă, așa că Hibernate face un tabel separat, experience_technologies,
    // legat de experiență prin experience_id (cheie străină).
    //EAGER → când citește experiența, aduce imediat și lista.
    //@OrderColumn → păstrează ordinea elementelor.
    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    private List<String> technologies = new ArrayList<>();

    //La fel, plus length = 500, pentru că bullet-urile sunt texte lungi.
    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    @Column(length = 500)
    private List<String> highlights = new ArrayList<>();

    //Constructor gol, cerut de JPA: Hibernate creează mai întâi un obiect gol și apoi îl completează cu valorile din tabel.
    public Experience(){

    }
    //Constructorul nostru. Îl vom folosi când încărcăm datele din CV.


    public Experience(ExperienceType type, String organization, String role, String location, String period, LocalDate startDate, String summary, List<String> technologies, List<String> highlights) {
        this.type = type;
        this.organization = organization;
        this.role = role;
        this.location = location;
        this.period = period;
        this.startDate = startDate;
        this.summary = summary;
        this.technologies = technologies;
        this.highlights = highlights;
    }

    //Getterele. Spring transformă obiectul în JSON citind valorile prin ele: din getRole() iese "role": "...".


    public LocalDate getStartDate() {
        return startDate;
    }

    public String getSummary() {
        return summary;
    }

    public Long getId() {
        return id;
    }

    public ExperienceType getType() {
        return type;
    }

    public String getOrganization() {
        return organization;
    }

    public String getRole() {
        return role;
    }

    public String getLocation() {
        return location;
    }

    public String getPeriod() {
        return period;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public List<String> getHighlights() {
        return highlights;
    }

    //experience               → id, type, organization, role, location, period
    //experience_technologies  → experience_id, technologies, technologies_order
    //experience_highlights    → experience_id, highlights, highlights_order
}
