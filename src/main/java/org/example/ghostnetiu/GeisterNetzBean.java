package org.example.ghostnetiu;

import org.example.ghostnetiu.entity.BergendePerson;
import org.example.ghostnetiu.entity.GeisterNetz;
import org.example.ghostnetiu.entity.MeldendePerson;
import org.example.ghostnetiu.entity.Person;
import org.example.ghostnetiu.persistence.DbEntityManager;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.ArrayList;
import java.util.List;

@Named
@RequestScoped
public class GeisterNetzBean {

    private String gpsStandort;
    private String geschaetzteGroesse;
    private GeisterNetz.Status status;
    private String name;
    private String telefonNummer;
    private boolean anonym;
    @Inject
    private DbEntityManager dbEntityManager;
    private int geisterNetzId;
    private String meldung;

    public GeisterNetzBean() {
    }

    public void setGpsStandort(String gpsStandort) {
        this.gpsStandort = gpsStandort;
    }

    public void setGeschaetzteGroesse(String geschaetzteGroesse) {
        this.geschaetzteGroesse = geschaetzteGroesse;
    }

    public void setStatus(GeisterNetz.Status status) {
        this.status = status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTelefonNummer(String telefonNummer) {
        this.telefonNummer = telefonNummer;
    }

    public void setGeisterNetzId(int geisterNetzId) {
        this.geisterNetzId = geisterNetzId;
    }

    public String getGpsStandort() {
        return gpsStandort;
    }

    public String getGeschaetzteGroesse() {
        return geschaetzteGroesse;
    }

    public GeisterNetz.Status getStatus() {
        return status;
    }

    public String getName() {
        return name;
    }

    public String getTelefonNummer() {
        return telefonNummer;
    }

    public int getGeisterNetzId() {
        return geisterNetzId;
    }

    public void setAnonym(boolean anonym) {
        this.anonym = anonym;
    }

    public boolean isAnonym() {
        return anonym;
    }

    public List<GeisterNetz> getAllGeisterNetze(){
        return dbEntityManager.getAllGeisterNetze();
    }

    public String getMeldung(){
        return this.meldung;
    }

    public void setMeldung(String meldung) {
        this.meldung = meldung;
    }


    public void geisterNetzZurBergungMarkieren(int id){
        GeisterNetz g = dbEntityManager.getGeisterNetz(id);
        BergendePerson person = new BergendePerson();
        person.setName(this.name);
        person.setTelefonNummer(this.telefonNummer);
        if (g.getBergendePerson() != null){
            meldung ="Dieses Geisternetz wurde bereits einer bergenden Person zugeordnet.";
            return;
        }
        List<BergendePerson> bergendePersonenList = new ArrayList<>(dbEntityManager.getAllBergendePersonen());
        int i = 0;
        while (i < bergendePersonenList.size()){
            BergendePerson zuPruefendePerson = bergendePersonenList.get(i);
            if(person.getTelefonNummer().equals(zuPruefendePerson.getTelefonNummer()) && person.getName().equals(zuPruefendePerson.getName())){
                person = bergendePersonenList.get(i);
                g.setStatus(GeisterNetz.Status.BERGUNG_BEVORSTEHEND);
                g.setBergendePerson(person);
                dbEntityManager.updateGeisterNetz(g);
                meldung = "Super! Viel Erfolg beim bergen.";
                return;
            }
            i++;
        }
        g.setStatus(GeisterNetz.Status.BERGUNG_BEVORSTEHEND);
        g.setBergendePerson(person);
        dbEntityManager.updateGeisterNetzMitPerson(g, person);
        meldung = "Super! Viel Erfolg beim bergen.";
    }

    public List<GeisterNetz> getZuBergendeGeisterNetze(){
        int i = 0;
        List<GeisterNetz> geisterNetze = getAllGeisterNetze();
        List<GeisterNetz> geisterNetzeGefiltert = new ArrayList<>();
        GeisterNetz geisterNetz = new GeisterNetz();
        while(i < geisterNetze.size()){
            geisterNetz = geisterNetze.get(i);
            if (geisterNetz.getStatus() == GeisterNetz.Status.GEMELDET){
                geisterNetzeGefiltert.add(geisterNetz);
            }
            i++;
        }
        return geisterNetzeGefiltert;
    }


    public void geisterNetzMelden(){
        GeisterNetz geisterNetz = new GeisterNetz();
        geisterNetz.setGpsStandort(this.gpsStandort);
        geisterNetz.setGeschaetzteGroesse(this.geschaetzteGroesse);
        geisterNetz.setStatus(GeisterNetz.Status.GEMELDET);
        MeldendePerson person = new MeldendePerson();

        if(this.anonym || this.telefonNummer.isEmpty()){
            person.setName(this.name);
            person.setTelefonNummer(null);
            person.setAnonym(true);
        } else {
            person.setName(this.name);
            person.setTelefonNummer(this.telefonNummer);
            person.setAnonym(false);
        }

        geisterNetz.setMeldendePerson(person);
        dbEntityManager.persistGeisternetz(geisterNetz, person);
        meldung = "Geisternetz erfolgreich gemeldet.";
    }

    public List<GeisterNetz> getAleZuBergendenGeisterNetze(){
        int i = 0;
        List<GeisterNetz> geisterNetze = getAllGeisterNetze();
        List<GeisterNetz> geisterNetzeGefiltert = new ArrayList<>();
        GeisterNetz geisterNetz = new GeisterNetz();
        while(i < geisterNetze.size()){
            geisterNetz = geisterNetze.get(i);
            if (geisterNetz.getStatus() == GeisterNetz.Status.BERGUNG_BEVORSTEHEND){
                geisterNetzeGefiltert.add(geisterNetz);
            }
            i++;
        }
        return geisterNetzeGefiltert;
    }

    public void geisterNetzBergen(int id){
        GeisterNetz g = dbEntityManager.getGeisterNetz(id);
        if (g.getStatus() == GeisterNetz.Status.BERGUNG_BEVORSTEHEND) {
            g.setStatus(GeisterNetz.Status.GEBORGEN);
            dbEntityManager.updateGeisterNetz(g);
            meldung = "Geisternetz erfolgreich geborgen.";
        } else {
            meldung = "Für das Geisternetz ist keine Bergung angekündigt, bitte prüfen und ggf. kennzeichnen!";
        }
    }

}

