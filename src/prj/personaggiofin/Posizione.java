/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.personaggiofin;

/**
 *
 * @author Loren
 */
public class Posizione {

    private int x;
    private int y;

    public Posizione(int x, int y) {
        setX(x);
        setY(y);
    }

    public Posizione(Posizione pos) {
        setX(pos.getX());
        setY(pos.getY());
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("x non valida");
        }
        this.x = x;
    }

    public void setY(int y) {
        if (y < 0) {
            throw new IllegalArgumentException("y non valida");
        }
        this.y = y;
    }

    public int calcDistanza(Posizione pos2) {
        if (pos2 == null) {
            throw new IllegalArgumentException("posizione nulla");
        }
        int dx = x - pos2.getX();
        int dy = y - pos2.getY();
        return (int) Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "Posizione{" + "x=" + x + ", y=" + y + '}';
    }
}
