/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Mago extends Eroe {

    private int risorsaMagica;

    /**
     *
     * @param nome
     * @param pv
     * @param atk
     * @param def
     * @param range
     * @param pos
     * @param rm risorsa magica
     */
    public Mago(String nome, int pv, int atk, int def, int range, Posizione pos, int rm) {
        super(nome, pv, atk, def, range, pos);
        if (rm < 0 || rm > 100) { //la rm non può essere negativa o maggiore di 100
            throw new IllegalArgumentException("La risorsa magica del mago non può essere negativa e non può essere maggiore di 100");
        }
        this.risorsaMagica = rm;
    }

    /**
     * abilita speciale dal mago, recuperare risorsa magica, aumentiamo di 20
     * unità
     */
    public void recuperaRisorsaMagica() {
        this.risorsaMagica += 20;

        if (risorsaMagica > 100) { //100 è la risorsa massima, non si può superare questo numero, serve per non rendere troppo forte il mago
            this.risorsaMagica = 100;
        }
    }

    /**
     *
     * @return se ha risorsa magica a sufficienza, almeno 10 unità, il suo
     * attacco si raddoppia altrimenti esegue un attacco base molte debole
     */
    @Override
    public int attacca() {
        int ris = 0;
        if (risorsaMagica - 10 >= 0) {
            risorsaMagica -= 10;
            ris = super.getAtk() * 2;
        } else {
            ris = super.getAtk();
        }
        return ris;
    }

    /**
     *
     * @return
     */
    public int getRisorsaMagica() {
        return risorsaMagica;
    }

    /**
     *
     * @return
     */
    @Override
    public String toString() {
        return "Mago{" + super.toString() + "risorsaMagica=" + risorsaMagica + '}';
    }

}
