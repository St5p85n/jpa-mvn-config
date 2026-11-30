package com.gl.repository;

import com.gl.model.Abonnee;

import java.util.List;

public interface AbonneRepository {
    public void saveAbonne(Abonnee ab);
    public Abonnee getAbonneById(Long id);
    public List<Abonnee> findAllAbonne();
}
