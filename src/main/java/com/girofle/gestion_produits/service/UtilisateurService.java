package com.girofle.gestion_produits.service;

import java.util.List;

import com.girofle.gestion_produits.entity.Utilisateur;

public interface UtilisateurService {
    Utilisateur ajouter(Utilisateur utilisateur);

    List<Utilisateur> getAll();

    Utilisateur getById(Long id);

    void supprimer(Long id);

    Utilisateur getByTelephone(String telephone);
}
