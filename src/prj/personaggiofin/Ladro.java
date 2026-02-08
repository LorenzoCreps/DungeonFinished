/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
/**
 * Classe che rappresenta un Ladro, un eroe agile capace di infliggere colpi
 * critici e ridurre il danno subito grazie alla schivata.
 */
public class Ladro extends Eroe {

    private final int critChance;    // percentuale (0-100)
    private final int dodgeChance;   // percentuale (0-100)

    public Ladro(String nome, int pv, int atk, int def, int range, Posizione pos, int critChance, int dodgeChance) {
        super(nome, pv, atk, def, range, pos);
        this.critChance = critChance;
        this.dodgeChance = dodgeChance;
    }

    /**
     * quetso metodo ha una possibilita casuale di recare danno doppio
     *
     * @return il danno emanato
     */
    @Override
    public int attacca() {
        int danno = super.getAtk();
        int rnd = (int) (Math.random() * 100);

        if (rnd < critChance) {
            danno = super.getAtk() * 2;
        }
        if (super.isMorto()) {
            throw new IllegalArgumentException("il personaggio è già morto");
        } else {
            return danno;
        }
    }

    /**
     * ha la possibilità casuale di non prendere alcun danno (non si applica il
     * metodo super.prendiDanno)
     *
     * @param danno
     */
    @Override
    public void prendiDanno(int danno) {
        int rnd = (int) (Math.random() * 100);

        if (rnd >= dodgeChance) {
            super.prendiDanno(danno);
        }
    }

    @Override
    public String toString() {
        return "Ladro{" + super.toString() + "critChance=" + critChance + ", dodgeChance=" + dodgeChance + '}';
    }

}
