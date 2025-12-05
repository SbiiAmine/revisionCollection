/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package agencedelocationdevoiture;

import java.util.List;
import java.util.Vector;


public class ListVoitures {
    private List<Voiture> voitures;

    public ListVoitures(List<Voiture> voitures) { 
        this.voitures =  new Vector<>(voitures);
    }
    public ListVoitures() {
        this.voitures = new Vector<>();
    }
    public List<Voiture> getVoitures() {
        return new Vector<>(voitures);
    }
    public void setVoitures(List<Voiture> voitures) {
        this.voitures = new Vector<>(voitures);
    }
    public void ajoutVoiture(Voiture v) throws VoitureException{
        if (v == null) throw new VoitureException("voiture vide");
        if (voitures.contains(v)) throw new VoitureException(" voiture existe deja");
        voitures.add(v);
    }

    public void supprimeVoiture(Voiture v) throws VoitureException{
        if (v == null) throw new VoitureException("voiture vide");
        boolean removed = voitures.remove(v);
        if (!removed) throw new VoitureException("voiture nexiste pas");
    }

    public int size(){
        return voitures.size();
    }
    public void affiche(){
        if (voitures.isEmpty()) {
            System.out.println(" voiture non dispo");
            return;
        }
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }

    @Override
    public String toString() {
        return "ListVoitures: " + "voitures=" + voitures ;
    }

}
