package com.girofle.gestion_produits.service.serivceImpl;

import java.util.List;

import com.girofle.gestion_produits.entity.Utilisateur;
import com.girofle.gestion_produits.repository.UtilisateurRepository;
import com.girofle.gestion_produits.service.UtilisateurService;

public class UtilisateurServiceImpl implements UtilisateurService{

    private UtilisateurRepository repository;

    UtilisateurServiceImpl(UtilisateurRepository repoistory) {
        this.repository = repository;
    }

    @Override
    public Utilisateur ajouter(Utilisateur utilisateur) {
       return repository.save(utilisateur);

    }

    @Override
    public List<Utilisateur> getAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAll'");
    }

    @Override
    public Utilisateur getById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getById'");
    }

    @Override
    public void supprimer(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'supprimer'");
    }

    @Override
    public Utilisateur getByTelephone(String telephone) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getByTelephone'");
    }
}
