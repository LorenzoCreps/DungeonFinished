/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Mostro extends Personaggio {

    public Mostro(String nome, int pv, int atk, int def, int range, Posizione pos) {
        super(nome, pv, atk, def, range, pos);
    }

    @Override
    public int attacca() {
        return super.getAtk();
    }

    @Override
    public Posizione getPos() {
        return super.getPos();
    }

    @Override
    public void setPos(Posizione pos) {
        super.setPos(pos);
    }

    @Override
    public void prendiDanno(int atkNemico) {
        if (atkNemico < 0) {
            throw new IllegalArgumentException("Il danno non può essere negativo");
        }

        int danno = atkNemico - (super.getDef() * atkNemico / 100);
        if (danno > 0) {
            super.setPv(super.getPv() - danno);
        }
        if (isMorto()) {
            super.setPv(0);
        }

    }

    @Override
    public String toString() {
        return "Mostro{" + super.toString() + '}';
    }

}
