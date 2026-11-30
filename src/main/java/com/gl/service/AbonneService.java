package com.gl.service;

import com.gl.model.Abonnee;
import com.gl.repository.AbonneRepository;

import java.util.List;
import java.util.Scanner;

public class AbonneService {
    private Scanner clavier = new Scanner(System.in);
    private final AbonneRepository abonneRepository;
    public AbonneService(AbonneRepository abonneRepository) {
        this.abonneRepository = abonneRepository;
    }
    public Abonnee scanAbonnee() {
        IO.println("Entrer le nom");
        String nom = clavier.nextLine();
        IO.println("Entrer le prenom");

        String prenom = IO.readln();
        return new Abonnee(null, nom, prenom);
    }

    public List<Abonnee> findAllAbonnee() {
        return abonneRepository.findAllAbonne();
    }
    public void addAbonnee(Abonnee abonnee) {
        abonneRepository.saveAbonne(abonnee);
    }
}
