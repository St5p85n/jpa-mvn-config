package com.gl.repository.imple;

import com.gl.exception.AbonneExist;
import com.gl.model.Abonnee;
import com.gl.repository.AbonneRepository;

import java.util.ArrayList;
import java.util.List;

public class AbonneRepositoryImple implements AbonneRepository {
    List<Abonnee> abonnees = new ArrayList<>();
    @Override
    public void saveAbonne(Abonnee ab) {
        if (getAbonneById(ab.getId())!=null) throw new AbonneExist("Abonnee exist");
        abonnees.add(ab);
    }

    @Override
    public Abonnee getAbonneById(Long id) {
        for (Abonnee ab : abonnees) {
            if (ab.getId().equals(id)) {
                return ab;
            }
        }
        return null;
    }

    @Override
    public List<Abonnee> findAllAbonne() {
        return List.of();
    }
}
