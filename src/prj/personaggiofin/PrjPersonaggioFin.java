/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class PrjPersonaggioFin {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Gioco gioco = new Gioco();

        try {
            gioco.selezionaClasse("guerriero", "Conan");
            gioco.creaTabellone(2, 3);
            gioco.riempiStanzeConMostri();

            System.out.println(gioco.getStatoPartita());

            // Prima azione
            gioco.muovi("destra");
            System.out.println(gioco.getStatoPartita());

            // Seconda azione
            gioco.attacca();
            System.out.println(gioco.getStatoPartita());

        } catch (Exception e) {
            System.out.println("ERRORE: " + e.getMessage());
        }
    }
}
