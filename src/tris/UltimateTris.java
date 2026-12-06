// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;   // vi servirà

/**
 * Una partita di Ultimate Tris: nove tris piccoli dentro un tris grande, 3 × 3.
 * Una casella si indica con quattro numeri da 0 a 2: rigaGrande e colonnaGrande dicono il tris
 * piccolo, riga e colonna la casella dentro il tris piccolo (dall'alto e da sinistra).
 *
 * Le regole:
 * 1. Comincia X; poi si gioca a turno. Si gioca in una casella vuota.
 * 2. La casella in cui si gioca manda l'altro nel tris piccolo nella stessa posizione: chi gioca
 *    nella casella (riga, colonna) di un tris piccolo manda l'avversario nel tris piccolo
 *    (riga, colonna) del tris grande. Alla prima mossa si gioca dove si vuole.
 * 3. Un tris piccolo lo vince chi ci fa tris per primo; da quel momento lì non si gioca più.
 *    Un tris piccolo pieno senza tris non lo vince nessuno.
 * 4. Se il tris piccolo dove si è mandati è già vinto o pieno, si gioca in qualunque tris piccolo
 *    non vinto e non pieno.
 * 5. Vince la partita chi vince tre tris piccoli in fila (riga, colonna o diagonale del tris grande):
 *    lì la partita finisce, e non si gioca più.
 *    Se non resta nessuna mossa possibile e nessuno ha vinto, la partita finisce pari.
 */
public class UltimateTris {

    private Segno turno;
    private Griglia<Griglia<Segno>> grande;
    private int rigaScelta;
    private int colonnaScelta;
    private boolean partitaFinita;
    


    // scrivete qui i campi che vi servono: le caselle in una Griglia (un tris piccolo è una
    // Griglia<Segno>, il tris grande una Griglia<Griglia<Segno>>), di chi è il turno, dove si è mandati

    /** Una partita nuova: tutte le caselle vuote, tocca a X, si gioca dove si vuole. */
    public UltimateTris() {

        grande = new Griglia <>(3,3);

        for (int r = 0; r < 3; r++) {

            for(int c = 0; c < 3; c++) {

                grande.metti(r, c, new Griglia<Segno>(3,3));
            }
        }

        turno = Segno.X;
        rigaScelta = -1;
        colonnaScelta = -1;
        partitaFinita = false;
        
    }

    /** Chi deve giocare adesso: X o O. */
    public Segno getTurno() {

        return turno; 
    }

    /** Il segno nella casella, o null se è vuota. Se uno dei numeri non è fra 0 e 2 lancia IllegalArgumentException. */
    public Segno get(int rigaGrande, int colonnaGrande, int riga, int colonna) {

        if (rigaGrande < 0 || rigaGrande > 2 || 
            colonnaGrande < 0 || colonnaGrande > 2 ||
             riga < 0 || riga > 2 || colonna < 0 || colonna > 2) {

            throw new IllegalArgumentException("Coordinate non valide");
        }
        return grande.get(rigaGrande, colonnaGrande).get(riga, colonna); // scrivete qui
    }

    /** Chi ha vinto il tris piccolo (rigaGrande, colonnaGrande), o null se non l'ha vinto nessuno. Se fuori, IllegalArgumentException. */
    public Segno getVincitore(int rigaGrande, int colonnaGrande) {
         if (rigaGrande < 0 || rigaGrande > 2 || 
            colonnaGrande < 0 || colonnaGrande > 2) {

                throw new IllegalArgumentException("Coordinate non valide");

            }

        for (int r = 0; r < 3; r ++) {

            Segno s = get(rigaGrande, colonnaGrande, r, 0); 

                if (s != null &&

                    s == get(rigaGrande, colonnaGrande, r, 1) &&
                    s == get(rigaGrande, colonnaGrande, r, 2)) {

                    return s;

                    }

                
            }
            for (int c = 0; c < 3; c++) {

                 Segno s = get(rigaGrande, colonnaGrande, 0, c);

                if (s != null &&

                    s == get(rigaGrande, colonnaGrande, 1, c) &&
                    s == get(rigaGrande, colonnaGrande, 2, c)) {

                    return s;


            }

             s = get(rigaGrande, colonnaGrande, 0, 0);

             if (s != null &&

                    s == get(rigaGrande, colonnaGrande, 1, 1) &&
                    s == get(rigaGrande, colonnaGrande, 2, 2)) {

                    return s;


            }

            s = get(rigaGrande, colonnaGrande, 0, 2);

             if (s != null &&

                    s == get(rigaGrande, colonnaGrande, 1, 1) &&
                    s == get(rigaGrande, colonnaGrande, 2, 0)) {

                    return s;

            }
            
            
        }
        return null; 
    }

    /** Chi ha vinto la partita, o null se non l'ha vinta nessuno (ancora, o perché è finita pari). */
    public Segno getVincitore() {
       for (int r = 0; r < 3; r ++) {

        Segno s = getVincitore(r,0);

        if(s != null &&
            s == getVincitore(r,1) &&
            s == getVincitore(r,2)) {

                return s;


            }

       }

            for (int c = 0; c < 3; c++) {

            Segno s = getVincitore(0, c);

            if(s != null &&
            s == getVincitore(1,c) &&
            s == getVincitore(2, c)) {

                return s;


            }

        }


        Segno s = getVincitore(0, 0);


        if(s != null &&
            s == getVincitore(1,1) &&
            s == getVincitore(2, 2)) {

                return s;

            }

        s = getVincitore(0, 2);

        if(s != null &&
            s == getVincitore(1,1) &&
            s == getVincitore(2, 0)) {

                return s;


            }

       
        return null; 
    }

    /** Vero se la partita è finita: qualcuno l'ha vinta, o non resta nessuna mossa possibile. */
    public boolean isFinita() {

        if(getVincitore() != null) {

            return true;
        }


        for (int rg= 0; rg < 3; rg++) {

            for(int cg = 0; cg <3; cg++){

                if(getVincitore(rg, cg) == null && !trisPieno(rg, cg)) {

                    return false;
                }
            }

        }
        
        return true; 
    }

    /**
     * Vero se chi ha il turno può giocare in quella casella, secondo le regole: i numeri fra 0 e 2,
     * la partita non finita, la casella vuota, il tris piccolo non vinto, e quello dove si è mandati
     * (o uno qualunque non vinto e non pieno, se quello dove si è mandati è vinto o pieno).
     */

    private boolean trisPieno(int rigaGrande, int colonnaGrande) {

        for(int r = 0; r < 3; r++) {

            for(int c = 0; c < 3; c++) {

                 if(get(rigaGrande, colonnaGrande, r, c) == null) {

                return false;
                }
            }
        
        }

        return true; 
    }
    public boolean isValida(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        

        if (rigaGrande < 0 || rigaGrande > 2 ||
            colonnaGrande < 0 || colonnaGrande > 2 ||
            riga < 0 || riga > 2 ||
            colonna < 0 || colonna > 2) {

                return false;
            }

            if(isFinita()) {

                return false;
            }

            if(get(rigaGrande, colonnaGrande, riga, colonna) != null) {

                return false;
            }

            if(getVincitore(rigaGrande, colonnaGrande) != null || trisPieno(rigaGrande, colonnaGrande)) {

                return false;
            }

            if(rigaScelta == -1 && colonnaScelta == -1) {

                return true;
            }

            boolean destinazioneLibera = getVincitore(rigaScelta, colonnaScelta) == null && !trisPieno(rigaScelta, colonnaScelta);


            if(!destinazioneLibera) {
                return true;
            }

            return rigaGrande == rigaScelta && colonnaGrande == colonnaScelta;
        
    }

    /**
     * Mette il segno di chi ha il turno nella casella, e passa il turno all'altro.
     * Se la mossa non è valida (isValida è falso) lancia IllegalArgumentException, e la partita non cambia.
     */
    public void gioca(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if(!isValida(rigaGrande, colonnaGrande, riga, colonna)) {
            throw new IllegalArgumentException("Mossa non valida");
        }

        grande.get(rigaGrande, colonnaGrande).metti(riga, colonna, turno);

        rigaScelta = riga;
        colonnaScelta = colonna;

        turno = turno.altro();
    }
}
