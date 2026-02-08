/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Orco extends Mostro {

    private int furia; // aumenta il danno extra quando subisce attacchi
    private final int MAX_FURRYNESS = 50;

    public Orco(String nome, Posizione pos) {
        super(nome, 80, 20, 5, 1, pos);
        this.furia = 0;
    }

    /**
     * Attacco con danno extra dato dalla furyness
     *
     * @return
     */
    @Override
    public int attacca() {
        return super.getAtk() + furia;
    }

    /**
     * Subisce danno e aumenta furyness
     *
     * @param danno
     */
    @Override
    public void prendiDanno(int danno) {
        super.prendiDanno(danno);
        if (!isMorto()) {
            furia += danno / 2;
            if (furia > MAX_FURRYNESS) {
                furia = MAX_FURRYNESS;
            }
        }
    }

    /**
     * Abilità speciale: 
     *
     * @return attacco potenziato usando furyness
     */
    public int abilitaSpeciale() {
        int dannoSpeciale = super.getAtk() + furia;
        furia = 0; // reset dopo abilità speciale
        return dannoSpeciale;
    }

    public int getFuryness() {
        return furia;
    }

    @Override
    public String toString() {
        return "Orco{" + super.toString() + "furia=" + furia + ", MAX_FURRYNESS=" + MAX_FURRYNESS + '}';
    }

}
