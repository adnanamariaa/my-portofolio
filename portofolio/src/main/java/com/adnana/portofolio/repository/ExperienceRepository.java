package com.adnana.portofolio.repository;

import com.adnana.portofolio.model.Experience;
import com.adnana.portofolio.model.ExperienceType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
//repository - vorbeste cu baza de date, accesul la ea
//e o interfata, are doar titlurile metodelor, fara cod
//extends JpaRepository<Experience, Long> → „lucrez cu Experience, iar cheia ei primară e de tip Long”.
//Primești gata făcute findAll(), findById(), save(), deleteById().
//findByType → Spring citește numele metodei și scrie singur SELECT ... WHERE type = ?.
//Cine scrie codul? Spring, la pornire. El creează o clasă care implementează interfața.
public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findAllByOrderByStartDateAsc();

    List<Experience> findByTypeOrderByStartDateAsc(ExperienceType type);
}
