package sn.edu.ept.milia.VenteVeloApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "employe", catalog = "vente")
public class Employe extends Personne {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "ACTIF", nullable = false)
    private Byte actif;

    @ManyToOne
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne
    @JoinColumn(name = "MANAGER_ID")
    private Employe manager;
}
