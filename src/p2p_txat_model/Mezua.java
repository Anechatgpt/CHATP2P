package p2p_txat_model;

import java.io.Serializable;
import java.util.Date;

// Serializable inplementatu behar du sarean bidali ahal izateko [cite: 952]
public class Mezua implements Serializable {

    // Eremuak pribatuak, enkapsulazioa mantentzeko [cite: 1057]
    private String igorlea;
    private String edukia;
    private Date data;

    
    // Eraikitzailea [cite: 1267]
    public Mezua(String igorlea, String edukia) {
        this.igorlea = igorlea; // 'this' erabili eremua eta parametroa bereizteko [cite: 1281]
        this.edukia = edukia;
        this.data = new Date(); // java.util.Date
    }

    // Getter metodo publikoak [cite: 1056]
    public String getIgorlea() {
        return igorlea;
    }

    public String getEdukia() {
        return edukia;
    }

    @Override
    public String toString() {
        // Object klasearen metodo bat gainidazten [cite: 1102, 1105]
        return "[" + data.toString() + "] " + igorlea + ": " + edukia;
    }
}