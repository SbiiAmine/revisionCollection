/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package agencedelocationdevoiture;


public class CritereMarque implements Critere{

    private String marque;
    
    @Override
    public boolean estSatisfaitPar(Voiture v) {

        if (v == null) return false;
            String mar = v.getMarque();
            
        if (marque == null) {
                return mar == null;
            } else {
                return marque.equals(mar);
        }
    }
    
}
