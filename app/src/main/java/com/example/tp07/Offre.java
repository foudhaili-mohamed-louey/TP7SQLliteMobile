package com.example.tp07;

public class Offre {
    private int id;
    private String poste;
    private String description;

    public Offre(){

    }
    public Offre(int id,String poste,String description)
    {
        this.id = id;
        this.poste = poste;
        this.description = description;
    }

    public Offre(String poste,String description)
    {
       this.poste = poste;
       this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


}
