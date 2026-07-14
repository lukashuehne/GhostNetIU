package org.example.ghostnetiu.entity;

import javax.persistence.Entity;

@Entity
public class MeldendePerson extends Person {

    private boolean anonym = false;

    public MeldendePerson(){
    }

    public void setAnonym(boolean anonym) {
        this.anonym = anonym;
    }

    public boolean isAnonym() {
        return anonym;
    }

}
