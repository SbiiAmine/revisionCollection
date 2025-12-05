/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package agencedelocationdevoiture;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;


public class Agence {
 
    private String nom;
    private ListVoitures parking;    
    private Map<Client, ListVoitures> clientVoitureLoue; 

public Agence(String nom) {
    this.nom = nom;
    this.parking = new ListVoitures();
    this.clientVoitureLoue = new HashMap<>();   
}
public void ajoutVoiture(Voiture v) throws VoitureException{
    if (v == null) throw new VoitureException("voiture vide");
    if (parking.getVoitures().contains(v)) throw new VoitureException(" voiture existe deja");
    parking.ajoutVoiture(v);

}
public void suppVoiture(Voiture v)throws VoitureException{
if (v == null) throw new VoitureException("voiture vide");
    if (!parking.getVoitures().contains(v)) throw new VoitureException(" voiture n existe pas");
}

public void loueClientVoiture(Client cl, Voiture v)throws VoitureException{
 if (cl == null) throw new VoitureException("client vide");
        if (v == null) throw new VoitureException("voiture vide");
    if (!parking.getVoitures().contains(v)) throw new VoitureException(" voiture n existe pas");
    parking.supprimeVoiture(v);
    ListVoitures listeVoitures = clientVoitureLoue.get(cl);
    if (listeVoitures == null) {
        listeVoitures = new ListVoitures();
        clientVoitureLoue.put(cl, listeVoitures);
    }
    listeVoitures.ajoutVoiture(v);
}


public void retourClientVoiture(Client cl , Voiture v) throws VoitureException{
    if (cl == null) throw new VoitureException("client vide");
            if (v == null) throw new VoitureException("voiture vide");
        ListVoitures listeVoitures = clientVoitureLoue.get(cl);
        if (listeVoitures == null) throw new VoitureException(" client n'a pas de voiture louee");
        listeVoitures.supprimeVoiture(v);
        parking.ajoutVoiture(v);
}
public List<Voiture> selectVoitureSelonCritere(Critere c){
    if (c == null) return parking.getVoitures();
    List<Voiture> res = new Vector<>();
    for (Voiture v : parking.getVoitures()) {
        if (c.estSatisfaitPar(v)) res.add(v);
    }
    return res;
}


public Set<Client> ensembleClientsLoueurs(){
    return clientVoitureLoue.keySet();
}

public Collection<ListVoitures> collectionVoituresLouees(){
    return clientVoitureLoue.values();
}
public void afficheLesClientsEtLeursListesVoitures(){ 
    for (Map.Entry<Client, ListVoitures> entry : clientVoitureLoue.entrySet()) {
        Client client = entry.getKey();
        ListVoitures listVoitures = entry.getValue();
        System.out.println("client: " + client);
        System.out.println("voitures louees: ");
        listVoitures.affiche();
    }
}

public Map<Client, ListVoitures> triCodeCroissant(){
// à completer
}

public Map<Client, ListVoitures> triNomCroissant(){
    
}
    
}
