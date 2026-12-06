package griglia;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.lang.Iterable;

/**
 * Una griglia di righe x colonne caselle per qualunque tipo di valore.
 * Ogni casella e' vuota o contiene un valore di tipo T.
 */
public class Griglia<T> implements Iterable<T> {

 /** I valori delle caselle piene, riga per riga, da sinistra a destra (per il for). Ogni chiamata dà un iteratore
     *  nuovo, che parte dalla prima casella piena. */
    @Override 
    public Iterator<T> iterator(){
        return caselle.stream().filter(x -> x != null).iterator();

    }

    private final int righe;
    private final int colonne;
    private final List<T> caselle; // riga per riga; null = casella vuota

    public Griglia(int righe, int colonne) {
        if (righe < 1 || colonne < 1) {
            throw new IllegalArgumentException("dimensioni minori di 1");
        }
        this.righe = righe;
        this.colonne = colonne;
        this.caselle = new ArrayList<>();
        for (int i = 0; i < righe * colonne; i++) {
            caselle.add(null);
        }
    }

    private int posizione(int riga, int colonna) {
        return riga * colonne + colonna;
    }

    private void controlla(int riga, int colonna) {
        if (!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("casella fuori dalla griglia");
        }
    }

    private boolean isTris(List<T> linea) {
        T primo = linea.get(0);
        if (primo == null) {
            return false;
        }
        for (T x : linea) {
            if (x == null || !x.equals(primo)) {
                return false;
            }
        }
        return true;
    }

    public int getRighe() {
        return righe;
    }

    public int getColonne() {
        return colonne;
    }

    public boolean isDentro(int riga, int colonna) {
        return riga >= 0 && riga < righe && colonna >= 0 && colonna < colonne;
    }

    public T get(int riga, int colonna) {
        controlla(riga, colonna);
        return caselle.get(posizione(riga, colonna));
    }

    public void metti(int riga, int colonna, T valore) {
        controlla(riga, colonna);
        if (valore == null) {
            throw new IllegalArgumentException("valore null");
        }
        caselle.set(posizione(riga, colonna), valore);
    }

    public void svuota(int riga, int colonna) {
        controlla(riga, colonna);
        caselle.set(posizione(riga, colonna), null);
    }

    public boolean isVuota(int riga, int colonna) {
        controlla(riga, colonna);
        return caselle.get(posizione(riga, colonna)) == null;
    }

    public boolean isPiena() {
        for (T x : caselle) {
            if (x == null) {
                return false;
            }
        }
        return true;
    }

    public List<T> riga(int riga) {
        if (riga < 0 || riga >= righe) {
            throw new IllegalArgumentException("riga fuori dalla griglia");
        }
        List<T> risultato = new ArrayList<>();
        for (int c = 0; c < colonne; c++) {
            risultato.add(caselle.get(posizione(riga, c)));
        }
        return risultato;
    }

    public List<T> colonna(int colonna) {
        if (colonna < 0 || colonna >= colonne) {
            throw new IllegalArgumentException("colonna fuori dalla griglia");
        }
        List<T> risultato = new ArrayList<>();
        for (int r = 0; r < righe; r++) {
            risultato.add(caselle.get(posizione(r, colonna)));
        }
        return risultato;
    }

    public List<List<T>> linee() {
        List<List<T>> tutte = new ArrayList<>();
        for (int r = 0; r < righe; r++) {
            tutte.add(riga(r));
        }
        for (int c = 0; c < colonne; c++) {
            tutte.add(colonna(c));
        }
        if (righe == colonne) {
            List<T> principale = new ArrayList<>();
            List<T> secondaria = new ArrayList<>();
            for (int i = 0; i < righe; i++) {
                principale.add(caselle.get(posizione(i, i)));
                secondaria.add(caselle.get(posizione(i, colonne - 1 - i)));
            }
            tutte.add(principale);
            tutte.add(secondaria);
        }
        return tutte;
    }

    public T tris() {
        for (List<T> linea : linee()) {
            if (isTris(linea)) {
                return linea.get(0);
            }
        }
        return null;
    }
}
