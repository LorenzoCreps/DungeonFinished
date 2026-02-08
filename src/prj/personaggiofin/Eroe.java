package prj.personaggiofin;

public class Eroe extends Personaggio {

    public Eroe(String nome, int pv, int atk, int def, int range, Posizione pos) {
        super(nome, pv, atk, def, range, pos);
    }

    @Override
    public int attacca() {
        if (isMorto()) {
            throw new IllegalArgumentException("Il personaggio è morto e non può attaccare");
        } else {
            return super.getAtk();
        }
    }

    @Override
    public void prendiDanno(int atkNemico) {
        if (atkNemico < 0) {
            throw new IllegalArgumentException("Il danno non può essere negativo");
        }

        int danno = atkNemico - (super.getDef() * atkNemico / 100);
        if (danno > 0) {
            super.setPv(super.getPv() - danno);
        }
        if (isMorto()) {
            super.setPv(0);
        }
    }

    @Override
    public Posizione getPos() {
        return super.getPos();
    }

    @Override
    public void setPos(Posizione pos) {
        super.setPos(pos);
    }
}
