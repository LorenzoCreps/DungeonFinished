/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Cella {

    private Personaggio contenuto;

    public Cella() {
        this.contenuto = null;
    }

    public boolean isLibera() {
        return contenuto == null;
    }

    public Personaggio getContenuto() {
        return contenuto;
    }

    public void setContenuto(Personaggio contenuto) {
        this.contenuto = contenuto;
    }

    public void libera() {
        this.contenuto = null;
    }

    @Override
    public String toString() {
        if (contenuto == null) {
            return "[ ]";
        }
        return "[" + contenuto.getNome().charAt(0) + "]";
    }
}
