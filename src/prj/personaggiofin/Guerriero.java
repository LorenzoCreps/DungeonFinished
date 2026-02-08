/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Guerriero extends Eroe {

    private int scudo;
    private int scudoMax;

    public Guerriero(String nome, int pv, int atk, int def, int range,
            Posizione pos, int scudoMax) {

        super(nome, pv, atk, def, range, pos);

        if (scudoMax < 0) {
            throw new IllegalArgumentException("scudo non valido");
        }

        this.scudoMax = scudoMax;
        this.scudo = scudoMax;
    }

    /**
     * Il guerriero assorbe danno prima con lo scudo, poi con i PV
     *
     * @param atkNemico
     */
    @Override
    public void prendiDanno(int atkNemico) {
        if (atkNemico < 0) {
            throw new IllegalArgumentException("danno non valido");
        }

        int danno = atkNemico - (super.getDef() * atkNemico / 100);

        if (danno > 0) {
            if (scudo > 0) {
                danno = scudo - danno;
            }

            super.setPv(super.getPv() - danno);
        }
        if (super.getPv() < 0) {
            super.setPv(0);
        }
    }

    /**
     * Ripristina completamente lo scudo
     */
    public void rigeneraScudo() {
        scudo = scudoMax;
    }

    public int getScudo() {
        return scudo;
    }

    public int getScudoMax() {
        return scudoMax;
    }

    @Override
    public String toString() {
        return "Guerriero{" + super.toString() + "scudo=" + scudo + "scudo Massimo" + scudoMax + '}';
    }
}
