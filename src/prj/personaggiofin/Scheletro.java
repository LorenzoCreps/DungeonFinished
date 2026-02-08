/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Scheletro extends Mostro {

    private final int armatura;           // difesa extra
    private int rigenerazioni;      // quante volte può rigenerarsi

    public Scheletro(String nome, Posizione pos) {
        super(nome, 50, 16, 10, 1, pos);
        this.armatura = 5;
        this.rigenerazioni = 2;
    }

    @Override
    public void prendiDanno(int danno) {
        super.prendiDanno(danno - armatura);
    }

    public void rigenera() {
        if (rigenerazioni > 0 && !isMorto()) {
            super.setPv(super.getPv() + 10);
            if (super.getPv() > 50) {
                super.setPv(50);
            }
            rigenerazioni--;
        }
    }

    @Override
    public String toString() {
        return "Scheletro{" + super.toString() + "armatura=" + armatura + ", rigenerazioni=" + rigenerazioni + '}';
    }

}
