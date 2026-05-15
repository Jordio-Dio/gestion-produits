package com.girofle.gestion_produits.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.girofle.gestion_produits.entity.Utilisateur;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long>{
    Utilisateur findByTelephone(String telephone);
}
