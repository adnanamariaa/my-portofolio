package com.adnana.portofolio.controller;

import com.adnana.portofolio.model.Experience;
import com.adnana.portofolio.model.ExperienceType;
import com.adnana.portofolio.service.ExperienceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//ca la Service, ii spune lui Spring sa creeze un obiect(bean) din clasa asta
// ii spune ca clasa primeste cereri http si ca tot ce returneaza metodele ei trebuie transdormat in JSON
@RestController
//adresa de baza a controlleruui, adica tot ce e in clasa asta raspunde la /api/experiences
//prefixul /api este o conventie, ca sa se vada clar ca sunt adrese pentru date, nu pagini ale site ului
@RequestMapping("/api/experiences")
public class ExperienceController {

    private final ExperienceService experienceService;

    //Dependency Injection, exact ca in service, controller ul are nevoie de service, il cere in constructor, iar Spring i-l da
    public ExperienceController(ExperienceService experienceService){
        this.experienceService = experienceService;
    }

    @GetMapping //metoda de dub ea raspunde la cererile GET pe adresa clasei (/api/experiences)
    public List<Experience> getExperiences(
            @RequestParam(required = false)ExperienceType type){
        //@RequestParam → ia valoarea din adresă, din partea de după ?. Pentru /api/experiences?type=VOLUNTEERING, parametrul type primește VOLUNTEERING.
        //Numele parametrului Java (type) trebuie să fie la fel cu cel din adresă (?type=).
        //Spring transformă singur textul "VOLUNTEERING" în enum-ul ExperienceType.VOLUNTEERING.
        //required = false → parametrul e opțional. Dacă adresa e doar /api/experiences, type va fi null. Exact pentru cazul ăsta am scris ieri în service if (type == null) return findAll().
        //Controller-ul doar transmite cererea la service și returnează ce primește. Nicio logică aici.

        return experienceService.getExperiences(type);
        //Returnează o List<Experience>, adică obiecte Java. Dar pentru că avem @RestController, Spring le transformă automat în JSON, folosind getterele.
        // Librăria care face transformarea se numește Jackson și vine inclusă în Spring Web.
    }
}
