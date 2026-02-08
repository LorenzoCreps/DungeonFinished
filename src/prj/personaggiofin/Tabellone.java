/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Tabellone {

    private Stanza[][] stanze;
    private int righe;
    private int colonne;

    private int rCorrente;
    private int cCorrente;

    private Eroe giocatore;

    public Tabellone(int righe, int colonne, Eroe giocatore) {
        if (righe <= 0 || colonne <= 0 || giocatore == null) {
            throw new IllegalArgumentException("Parametri non validi");
        }

        this.righe = righe;
        this.colonne = colonne;
        this.giocatore = giocatore;

        stanze = new Stanza[righe][colonne];

        for (int i = 0; i < righe; i++) {
            for (int j = 0; j < colonne; j++) {
                stanze[i][j] = new Stanza(3, 9, 3, 9);
            }
        }

        rCorrente = 0;
        cCorrente = 0;

        stanze[0][0].inserisciGiocatore(giocatore);
    }

    public Stanza[][] getStanze() {
        return stanze;
    }

    public int getRighe() {
        return righe;
    }

    public int getColonne() {
        return colonne;
    }

    public int getrCorrente() {
        return rCorrente;
    }

    public int getcCorrente() {
        return cCorrente;
    }

    public Eroe getGiocatore() {
        return giocatore;
    }
    
    public Stanza getStanzaCorrente() {
        return stanze[rCorrente][cCorrente];
    }

    public void aggiorna() {
        if (getStanzaCorrente().isCompletata()) {
            spostaAllaProssimaStanza();
        }
    }

    private void spostaAllaProssimaStanza() {
        boolean avanzato = false;

        getStanzaCorrente().liberaCella(giocatore.getPos());

        if (cCorrente + 1 < colonne) {
            cCorrente++;
            avanzato = true;
        } else if (rCorrente + 1 < righe) {
            rCorrente++;
            cCorrente = 0;
            avanzato = true;
        }

        if (avanzato) {
            giocatore.setPos(new Posizione(0, 0));
            getStanzaCorrente().inserisciGiocatore(giocatore);
        }
    }

    public boolean isFinito() {
        boolean finito = true;

        for (int i = 0; i < righe; i++) {
            for (int j = 0; j < colonne; j++) {
                if (!stanze[i][j].isCompletata()) {
                    finito = false;
                }
            }
        }

        return finito;
    }
    
    

    @Override
    public String toString() {
        String txt = "Tabellone (" + righe + "x" + colonne + ")\n";

        for (int i = 0; i < righe; i++) {
            for (int j = 0; j < colonne; j++) {
                txt += "Stanza [" + i + "][" + j + "]\n";
                txt += stanze[i][j].toString();
            }
        }

        return txt;
    }

}
