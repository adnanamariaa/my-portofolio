package com.adnana.portofolio.service;

import com.adnana.portofolio.model.Experience;
import com.adnana.portofolio.model.ExperienceType;
import com.adnana.portofolio.repository.ExperienceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
//service - logica, decide ce date se returneaza
@Service
public class ExperienceService {

    //"Spring, creează tu un obiect din clasa asta.” Obiectul ăsta e un bean.
    //final - odata primit, nu mai poate fi schimbat
    private final ExperienceRepository experienceRepository;

    //Dependency injection. Service-ul are nevoie de repository, dar nu îl creează (new), ci îl cere în constructor.
    //Spring vede cererea și îi dă obiectul pe care l-a creat la pasul 6.
    public  ExperienceService(ExperienceRepository experienceRepository){
        this.experienceRepository = experienceRepository;
    }

    public List<Experience> getExperiences(ExperienceType type) {
        if (type == null) {
            return experienceRepository.findAllByOrderByStartDateAsc();
        }
        return experienceRepository.findByTypeOrderByStartDateAsc(type);
    }
}
