/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Necromante extends Mostro {

    private int caricaOscura;
    private final int timer;

    public Necromante(String nome, Posizione pos) {
        super(nome, 55, 18, 3, 3, pos);
        this.caricaOscura = 0;
        this.timer = 3;
    }

    /**
     * L'attacco accumula energia oscura. Ogni 3 attacchi infligge danno extra
     * una volta.
     *
     * @return
     */
    @Override
    public int attacca() {
        caricaOscura++;

        if (caricaOscura >= timer) {
            caricaOscura = 0;
            super.setAtk(super.getAtk()*2);
        }

        return super.getAtk();
    }

    public int getCaricaOscura() {
        return caricaOscura;
    }

    @Override
    public String toString() {
        return "Necromante{" + super.toString() + "caricaOscura=" + caricaOscura + ", timer=" + timer + '}';
    }

}
