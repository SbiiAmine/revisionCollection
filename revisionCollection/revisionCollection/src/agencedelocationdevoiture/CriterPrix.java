/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package agencedelocationdevoiture;


public class CriterPrix implements Critere{

    private float prix;
    
    @Override
    public boolean estSatisfaitPar(Voiture v) {
    if (v == null) return false;

        float pr= v.getPrixLocation();
        if (prix <= pr) {
            return true;
        } else {
            return false;
        }
    }
    
}
