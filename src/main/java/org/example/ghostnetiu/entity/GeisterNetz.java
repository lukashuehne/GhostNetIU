package org.example.ghostnetiu.entity;


import org.example.ghostnetiu.persistence.DbEntityManager;

import javax.persistence.*;

@Entity
public class GeisterNetz {

    public enum Status {
        GEMELDET,
        BERGUNG_BEVORSTEHEND,
        GEBORGEN,
        VERSCHOLLEN
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String geschaetzteGroesse;
    private String gpsStandort;

    @ManyToOne
    private BergendePerson bergendePerson;

    @ManyToOne
    private MeldendePerson meldendePerson;

    @Enumerated(EnumType.STRING)
    private Status status;

    public GeisterNetz() {
    }

    public void setGeschaetzteGroesse(String geschaetzteGroesse) {
        this.geschaetzteGroesse = geschaetzteGroesse;
    }

    public void setGpsStandort(String gpsStandort) {
        this.gpsStandort = gpsStandort;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getGeschaetzteGroesse() {
        return geschaetzteGroesse;
    }

    public String getGpsStandort() {
        return gpsStandort;
    }

    public Status getStatus() {
        return status;
    }

    public void setBergendePerson(BergendePerson bergendePerson) {
        this.bergendePerson = bergendePerson;
    }

    public BergendePerson getBergendePerson() {
        return bergendePerson;
    }

    public void setMeldendePerson(MeldendePerson meldendePerson) {
        this.meldendePerson = meldendePerson;
    }

    public MeldendePerson getMeldendePerson() {
        return meldendePerson;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
