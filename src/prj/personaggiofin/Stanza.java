/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
import java.util.ArrayList;
import java.util.Random;

public class Stanza {

    private Cella[][] mappa;
    private int larghezza;
    private int altezza;
    private Personaggio giocatore;
    private boolean completata;

    // Costruttore: crea una stanza casuale
    public Stanza(int minW, int maxW, int minH, int maxH) {
        if (minW <= 0 || minH <= 0 || minW > maxW || minH > maxH) {
            throw new IllegalArgumentException("Dimensioni non valide");
        }

        Random rnd = new Random();
        larghezza = rnd.nextInt(maxW - minW + 1) + minW;
        altezza = rnd.nextInt(maxH - minH + 1) + minH;
        this.completata = false;

        mappa = new Cella[altezza][larghezza];
        for (int i = 0; i < altezza; i++) {
            for (int j = 0; j < larghezza; j++) {
                mappa[i][j] = new Cella();
            }
        }
    }

    public Cella[][] getMappa() {
        return mappa;
    }

    public int getLarghezza() {
        return larghezza;
    }

    public int getAltezza() {
        return altezza;
    }

    public Personaggio getGiocatore() {
        return giocatore;
    }
    
    // Inserisce il giocatore
    public void inserisciGiocatore(Personaggio p) {
        if (p == null) {
            throw new IllegalArgumentException("Giocatore nullo");
        }

        Posizione pos = p.getPos();
        if (!isDentro(pos)) {
            throw new IllegalArgumentException("Posizione fuori stanza");
        }

        Cella c = getCella(pos);
        if (!c.isLibera()) {
            throw new IllegalStateException("Cella occupata");
        }

        giocatore = p;
        c.setContenuto(p);
    }

    // Inserisce un'entità generica (mostro / oggetto)
    public void inserisciEntita(Personaggio e, Posizione pos) {
        if (e == null || pos == null) {
            throw new IllegalArgumentException("Parametri null");
        }

        if (!isDentro(pos)) {
            throw new IllegalArgumentException("Posizione fuori stanza");
        }

        Cella c = getCella(pos);
        if (!c.isLibera()) {
            throw new IllegalStateException("Cella occupata");
        }

        c.setContenuto(e);
    }

    // Movimento del giocatore (solo celle adiacenti)
    public boolean muoviGiocatore(int dx, int dy) {
        boolean risultato = false;

        if (giocatore == null) {
            throw new IllegalStateException("Giocatore non presente");
        }

        Posizione attuale = giocatore.getPos();
        Posizione nuova = new Posizione(
                attuale.getX() + dx,
                attuale.getY() + dy
        );

        if (isDentro(nuova)) {
            Cella destinazione = getCella(nuova);

            if (destinazione.isLibera()) {
                getCella(attuale).libera();
                destinazione.setContenuto(giocatore);
                giocatore.setPos(nuova);
                risultato = true;
            }
        }

        return risultato;
    }

    // Libera una cella (morte mostro / raccolta oggetto)
    public void liberaCella(Posizione pos) {
        if (!isDentro(pos)) {
            throw new IllegalArgumentException("Posizione fuori stanza");
        }
        getCella(pos).libera();
    }

    // Controllo limiti
    private boolean isDentro(Posizione pos) {
        return pos.getX() >= 0 && pos.getX() < larghezza
                && pos.getY() >= 0 && pos.getY() < altezza;
    }

    public void aggiornaCompletamento() {
        boolean vuota = true;

        for (int i = 0; i < altezza; i++) {
            for (int j = 0; j < larghezza; j++) {
                Personaggio p = mappa[i][j].getContenuto();
                if (p != null && p != giocatore) {
                    vuota = false;
                }
            }
        }

        completata = vuota;
    }

    public Cella getCella(Posizione pos) {
        return mappa[pos.getY()][pos.getX()];
    }

    public void rimuoviEntita(Posizione pos) {
        if (!isDentro(pos)) {
            throw new IllegalArgumentException("Posizione fuori stanza");
        }

        mappa[pos.getY()][pos.getX()].libera();
        aggiornaCompletamento();
    }

    public boolean isCompletata() {
        return completata;
    }

    public boolean posizionaGiocatore(Eroe p, Posizione pos) {
        if (p == null || pos == null) {
            throw new IllegalArgumentException("Giocatore o posizione nulla");
        }
        if (!isDentro(pos) || !getCella(pos).isLibera()) {
            return false;
        }
        giocatore = p;
        p.setPos(pos);
        getCella(pos).setContenuto(p);
        return true;
    }

    private Posizione trovaCellaLibera() {
        Random rnd = new Random();
        ArrayList<Posizione> libere = new ArrayList<>();
        for (int y = 0; y < altezza; y++) {
            for (int x = 0; x < larghezza; x++) {
                if (mappa[y][x].isLibera()) {
                    libere.add(new Posizione(x, y));
                }
            }
        }
        if (libere.isEmpty()) {
            return null;
        }
        return libere.get(rnd.nextInt(libere.size()));
    }

    public boolean aggiungiMostro(Mostro m) {
        if (m == null) {
            return false;
        }

        Posizione pos = trovaCellaLibera();
        if (pos == null) {
            return false;
        }

        m.setPos(pos);
        getCella(pos).setContenuto(m);
        return true;
    }

    @Override
    public String toString() {
        String txt = "Stanza (" + larghezza + "x" + altezza + ")\n";

        for (int i = 0; i < altezza; i++) {
            for (int j = 0; j < larghezza; j++) {
                txt += mappa[i][j].toString();
            }
            txt += "\n";
        }

        return txt;
    }

}
