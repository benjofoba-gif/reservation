package com.example.reservation;

public class Reservation {
    private int id;
    private String date;
    private String heureDebut;
    private String heureFin;
    private String resource;
    private String userNom;
    private String userEmail;

    public Reservation() {}

    public Reservation(int id, String date, String heureDebut, String heureFin, 
                      String resource, String userNom, String userEmail) {
        this.id = id;
        this.date = date;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.resource = resource;
        this.userNom = userNom;
        this.userEmail = userEmail;
    }

    public int getId() { return id; }
    public String getDate() { return date; }
    public String getHeureDebut() { return heureDebut; }
    public String getHeureFin() { return heureFin; }
    public String getResource() { return resource; }
    public String getUserNom() { return userNom; }
    public String getUserEmail() { return userEmail; }

    public void setId(int id) { this.id = id; }
    public void setDate(String date) { this.date = date; }
    public void setHeureDebut(String heureDebut) { this.heureDebut = heureDebut; }
    public void setHeureFin(String heureFin) { this.heureFin = heureFin; }
    public void setResource(String resource) { this.resource = resource; }
    public void setUserNom(String userNom) { this.userNom = userNom; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
}
