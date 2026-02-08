/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
import java.util.Random;

/**
 * Classe centrale del gioco - Metodi di azione: void (lanciano eccezioni se non
 * possono procedere) - Metodi per visualizzazione: restituiscono String (da
 * stampare esternamente) - NESSUN System.out.println all'interno della classe
 */
public class Gioco {

    private Eroe eroe;
    private Tabellone tabellone;
    private boolean partitaInCorso;
    private final Random rnd;

    // Valori di default
    private static final class EroeDefault {

        static final int PV_G = 120, ATK_G = 18, DEF_G = 25, RANGE_G = 1;
        static final int PV_P = 100, ATK_P = 15, DEF_P = 35, RANGE_P = 1;
        static final int PV_M = 70, ATK_M = 22, DEF_M = 10, RANGE_M = 3;
        static final int PV_L = 85, ATK_L = 20, DEF_L = 15, RANGE_L = 2;
    }

    private static final class MostroDefault {

        static final int PV_GOB = 35, ATK_GOB = 12, DEF_GOB = 8, RNG_GOB = 1;
        static final int PV_SCH = 45, ATK_SCH = 14, DEF_SCH = 12, RNG_SCH = 1;
        static final int PV_NEG = 60, ATK_NEG = 18, DEF_NEG = 10, RNG_NEG = 4;
        static final int PV_ORC = 90, ATK_ORC = 20, DEF_ORC = 18, RNG_ORC = 1;
    }

    public Gioco() {
        partitaInCorso = false;
        rnd = new Random();
    }

    public void selezionaClasse(String tipoClasse, String nome) {
        if (partitaInCorso) {
            throw new IllegalStateException("Partita già iniziata");
        }

        String c = tipoClasse;
        Posizione pos = new Posizione(0, 0);

        switch (c) {
            case "guerriero" ->
                eroe = new Eroe(nome, EroeDefault.PV_G, EroeDefault.ATK_G, EroeDefault.DEF_G, EroeDefault.RANGE_G, pos);
            case "paladino" ->
                eroe = new Eroe(nome, EroeDefault.PV_P, EroeDefault.ATK_P, EroeDefault.DEF_P, EroeDefault.RANGE_P, pos);
            case "mago" ->
                eroe = new Eroe(nome, EroeDefault.PV_M, EroeDefault.ATK_M, EroeDefault.DEF_M, EroeDefault.RANGE_M, pos);
            case "ladro" ->
                eroe = new Eroe(nome, EroeDefault.PV_L, EroeDefault.ATK_L, EroeDefault.DEF_L, EroeDefault.RANGE_L, pos);
            default ->
                throw new IllegalArgumentException("Classe non riconosciuta: " + tipoClasse);
        }

        partitaInCorso = true;
    }

    public void creaTabellone(int righe, int colonne) {
        if (!partitaInCorso) {
            throw new IllegalStateException("Seleziona prima una classe");
        }
        if (righe < 1 || colonne < 1) {
            throw new IllegalArgumentException("Dimensioni tabellone non valide");
        }

        tabellone = new Tabellone(righe, colonne, eroe);
    }

    public void riempiStanzeConMostri() {
        if (tabellone == null) {
            throw new IllegalStateException("Tabellone non creato");
        }

        String[] tipi = {"goblin", "scheletro", "negromante", "orco"};

        for (int r = 0; r < tabellone.getRighe(); r++) {
            for (int c = 0; c < tabellone.getColonne(); c++) {
                Stanza s = tabellone.getStanze()[r][c];
                int min = (r == 0 && c == 0) ? 0 : 2;
                int max = (r == 0 && c == 0) ? 2 : 6;
                int quanti = min + rnd.nextInt(max - min + 1);

                for (int i = 0; i < quanti; i++) {
                    String tipo = tipi[rnd.nextInt(tipi.length)];
                    s.aggiungiMostro(creaMostro(tipo));
                }
            }
        }
    }

    public void muovi(String direzione) {
        if (!partitaInCorso || tabellone == null) {
            throw new IllegalStateException("Partita non attiva");
        }

        Stanza s = tabellone.getStanzaCorrente();
        int dx = 0, dy = 0;
        String d = direzione;

        switch (d) {
            case "n", "nord", "su" ->
                dy = -1;
            case "s", "sud", "giù" ->
                dy = 1;
            case "e", "est", "destra" ->
                dx = 1;
            case "o", "ovest", "sinistra" ->
                dx = -1;
            default ->
                throw new IllegalArgumentException("Direzione non valida: " + direzione);
        }

        if (!s.muoviGiocatore(dx, dy)) {
            throw new IllegalStateException("Impossibile muoversi in quella direzione");
        }

        s.aggiornaCompletamento();
        tabellone.aggiorna();
    }

    public void attacca() {
        if (!partitaInCorso || eroe == null || tabellone == null) {
            throw new IllegalStateException("Partita non attiva o componenti mancanti");
        }
        if (eroe.isMorto()) {
            throw new IllegalStateException("L'eroe è morto");
        }

        Stanza s = tabellone.getStanzaCorrente();
        Posizione pe = eroe.getPos();

        for (int y = 0; y < s.getAltezza(); y++) {
            for (int x = 0; x < s.getLarghezza(); x++) {
                Posizione p = new Posizione(x, y);
                Personaggio ent = s.getCella(p).getContenuto();

                if (ent instanceof Mostro && !ent.isMorto()) {
                    int dist = pe.calcDistanza(p);
                    if (dist >= 1 && dist <= eroe.getRange()) {
                        ent.prendiDanno(eroe.attacca());
                        if (ent.isMorto()) {
                            s.rimuoviEntita(p);
                        }
                        throw new IllegalStateException("il bersaglio non è in range!");
                    }
                }
            }
        }
        throw new IllegalStateException("Nessun nemico attaccabile nel range");
    }

    public String getInfoEroe() {
        if (eroe == null) {
            return "Nessun eroe selezionato";
        }
        return String.format("""
                             Eroe: %s (%s)
                             PV: %d
                             ATK: %d   DEF: %d   RANGE: %d
                             Posizione: %s""",
                eroe.getNome(),
                eroe.getClass().getSimpleName(),
                eroe.getPv(),
                eroe.getAtk(),
                eroe.getDef(),
                eroe.getRange(),
                eroe.getPos()
        );
    }

    public String getInfoStanzaCorrente() {
        String risultato = "";

        if (tabellone == null) {
            risultato = "Tabellone assente";
        } else {
            Stanza s = tabellone.getStanzaCorrente();
            if (s == null) {
                risultato = "Stanza non disponibile";
            } else {
                String completata = s.isCompletata() ? "si" : "no";
                risultato
                        = "Stanza " + tabellone.getrCorrente() + "," + tabellone.getcCorrente()
                        + " (" + s.getLarghezza() + "x" + s.getAltezza() + ")"
                        + " completata: " + completata + "\n"
                        + s.toString();
            }
        }

        return risultato;
    }

    public String getStatoPartita() {
        String risultato = "";

        risultato += "----- STATO PARTITA -----\n";
        risultato += getInfoEroe() + "\n";
        risultato += getInfoStanzaCorrente() + "\n";

        if (isVittoria()) {
            risultato += "HAI VINTO\n";
        } else if (isSconfitta()) {
            risultato += "HAI PERSO\n";
        }

        risultato += "-------------------------\n";
        return risultato;
    }

    public boolean isPartitaInCorso() {
        return partitaInCorso && tabellone != null && !tabellone.isFinito();
    }

    public boolean isVittoria() {
        return tabellone != null && tabellone.isFinito();
    }

    public boolean isSconfitta() {
        return eroe != null && eroe.isMorto();
    }

    private Mostro creaMostro(String tipo) {
        tipo = tipo.toLowerCase().trim();
        return switch (tipo) {
            case "goblin" ->
                new Mostro("Goblin", MostroDefault.PV_GOB, MostroDefault.ATK_GOB, MostroDefault.DEF_GOB, MostroDefault.RNG_GOB, new Posizione(0, 0));
            case "scheletro" ->
                new Mostro("Scheletro", MostroDefault.PV_SCH, MostroDefault.ATK_SCH, MostroDefault.DEF_SCH, MostroDefault.RNG_SCH, new Posizione(0, 0));
            case "negromante" ->
                new Mostro("Negromante", MostroDefault.PV_NEG, MostroDefault.ATK_NEG, MostroDefault.DEF_NEG, MostroDefault.RNG_NEG, new Posizione(0, 0));
            case "orco" ->
                new Mostro("Orco", MostroDefault.PV_ORC, MostroDefault.ATK_ORC, MostroDefault.DEF_ORC, MostroDefault.RNG_ORC, new Posizione(0, 0));
            default ->
                throw new IllegalArgumentException("Tipo mostro non riconosciuto: " + tipo);
        };
    }

}
