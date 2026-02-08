/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Goblin extends Mostro {

    private boolean velenoUsato;

    public Goblin(String nome, Posizione pos) {
        super(nome, 40, 15, 2, 1, pos);
        this.velenoUsato = false;
    }

    /**
     * Primo attacco avvelenato: infligge danno extra una sola volta
     *
     * @return
     */
    @Override
    public int attacca() {
        int danno = super.getAtk();

        if (!velenoUsato) {
            danno += 5;      // danno da veleno
            velenoUsato = true;
        }

        return danno;
    }

    public void Avvelena() {
        velenoUsato = false;
    }

    @Override
    public String toString() {
        return "Goblin{" + super.toString() + "velenoUsato=" + velenoUsato + '}';
    }

}
