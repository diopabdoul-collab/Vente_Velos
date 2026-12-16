package sn.edu.ept.milia.VenteVeloApi.dto;

import sn.edu.ept.milia.VenteVeloApi.entities.Employe;

public record EmployeSimple(
        Integer id,
        String prenom,
        String nom,
        String email,
        String telephone,
        Byte actif,
        String magasin,
        String manager) {

    public static EmployeSimple from(Employe e) {
        return new EmployeSimple(
                e.getId(),
                e.getPrenom(),
                e.getNom(),
                e.getEmail(),
                e.getTelephone(),
                e.getActif(),
                e.getMagasin() == null ? null : e.getMagasin().getNom(),
                e.getManager() == null ? null : e.getManager().getPrenom() + " " + e.getManager().getNom()
        );
    }
}
