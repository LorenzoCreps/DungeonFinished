/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public abstract class Personaggio implements Combattente, Posizionabile {

    private int range;
    private int def;
    private int atk;
    private int pv;
    private Posizione pos;
    private String nome;

    public Personaggio(String nome, int pv, int atk, int def, int range, Posizione pos) {
        this.nome = nome;
        if (pos == null) {
            throw new IllegalArgumentException("La posizione non può essere null");
        }
        this.pv = pv;
        this.atk = atk;
        this.def = def;
        this.range = range;
        this.pos = new Posizione(pos);
    }

    public String getNome() {
        return nome;
    }

    /**
     * Non accetta nomi vuoti
     *
     * @param nome
     */
    public final void setNome(String nome) {
        if (nome == null || nome.equals("")) {
            throw new IllegalArgumentException("nome non valido");
        }
        this.nome = nome;
    }

    /**
     * Costruttore di copia
     *
     * @param p, che sarebbe il peronaggio da copiare
     */
    public Personaggio(Personaggio p) {
        this.nome = p.nome;
        this.pv = p.pv;
        this.atk = p.atk;
        this.def = p.def;
        this.range = p.range;
        this.pos = new Posizione(p.pos);
    }

    public int getPv() {
        return pv;
    }

    public int getAtk() {
        return atk;
    }

    public int getDef() {
        return def;
    }

    public int getRange() {
        return range;
    }

    @Override
    public Posizione getPos() {
        return pos;
    }

    public void setPv(int pv) {
        if (pv < 0) {
            throw new IllegalArgumentException("I punti vita non possono essere negativi");
        }
        this.pv = pv;
    }

    public void setAtk(int atk) {
        if (atk <= 0) {
            throw new IllegalArgumentException("L'attacco deve essere > 0");
        }
        this.atk = atk;
    }

    public void setDef(int def) {
        if (def < 0) {
            throw new IllegalArgumentException("La difesa non può essere negativa");
        }
        this.def = def;
    }

    public void setRange(int range) {
        if (range <= 0) {
            throw new IllegalArgumentException("La portata deve essere almeno 1");
        }
        this.range = range;
    }

    @Override
    public void setPos(Posizione pos) {
        if (pos == null) {
            throw new IllegalArgumentException("La posizione non può essere null");
        }
        this.pos = new Posizione(pos);
    }

    public boolean isMorto() {
        return pv <= 0;
    }

    public int distanzaDa(Personaggio p) {
        if (p == null) {
            throw new IllegalArgumentException("personaggio nullo");
        }
        return pos.calcDistanza(p.getPos());
    }

    @Override
    public int attacca() {
        return atk;
    }

    @Override
    public void prendiDanno(int dmg) {
        setPv(getPv() - dmg);
    }

    @Override
    public String toString() {
        return "Personaggio{" + "nome=" + nome + ", pv=" + pv + ", atk=" + atk + ", def=" + def + ", range=" + range + ", pos=" + pos.toString() + '}';
    }
}
