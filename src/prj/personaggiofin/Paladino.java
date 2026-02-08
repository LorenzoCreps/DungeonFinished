/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Paladino extends Eroe {

    private int energia;           // energia divina attuale
    private int energiaMax;  // energia massima
    private int pvMax;       // punti vita massimi

    public Paladino(String nome, int pv, int atk, int def, int range, Posizione pos) {
        super(nome, pv, atk, def, range, pos);

        this.pvMax = pv;
        this.energiaMax = 100;
        this.energia = energiaMax;
    }

    public int getEnergiaMax() {
        return energiaMax;
    }

    public int getPvMax() {
        return pvMax;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public void setEnergiaMax(int energiaMax) {
        this.energiaMax = energiaMax;
    }

    public void setPvMax(int pvMax) {
        this.pvMax = pvMax;
    }

    public int getEnergia() {
        return energia;
    }

    /**
     * Attacco base: ricarica leggermente l'energia divina
     *
     * @return
     */
    @Override
    public int attacca() {
        ricaricaEnergia(5);
        return super.getAtk();
    }

    /**
     * Attacco potenziato: consuma energia per fare più danno
     *
     * @return
     */
    public int attaccoDivino() {
        int costo = 20;
        int danno = attacca();

        if (energia > costo) {
            energia -= costo;
            danno += 10;
        }
        return danno;
    }

    /**
     * Abilità speciale: cura se stesso consumando energia divina
     *
     * @throws java.lang.IllegalArgumentException
     */
    public void curaDivina() throws IllegalArgumentException {
        int costo = 30;
        int cura = 20;

        if (energia < costo || isMorto()) {
            throw new IllegalArgumentException("non hai abbstanza energia per curarti");
        }

        energia -= costo;
        super.setPv(super.getPv() + cura);
        if (super.getPv() > pvMax) {
            super.setPv(pvMax);
        }
    }

    /**
     * Ricarica l'energia senza superare il massimo
     */
    private void ricaricaEnergia(int valore) {
        energia += valore;
        if (energia > energiaMax) {
            energia = energiaMax;
        }
    }

    @Override
    public String toString() {
        return "Paladino{" + super.toString() + "energia=" + energia + ", energiaMax=" + energiaMax + ", pvMax=" + pvMax + '}';
    }

}
