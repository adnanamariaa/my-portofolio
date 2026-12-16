package com.adnana.portofolio.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String slug;

    @Column(length =  500)
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    @Column(length =  500)
    private List<String> technologies;

    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    @Column(length =  500)
    private List<String> highlights;

    protected Project (){

    }

    public Project(String name, String slug, String description, List<String> technologies, List<String> highlights) {
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.technologies = technologies;
        this.highlights = highlights;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public List<String> getHighlights() {
        return highlights;
    }
}
