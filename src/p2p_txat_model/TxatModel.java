package p2p_txat_model;

import java.util.ArrayList;
import java.util.List;
import p2p_txat_model.Mezua;

public class TxatModel {

    // Bildumak (Collections) erabiltzea array arruntak baino hobea da [cite: 3049]
    // Generikoak erabiltzen ditugu (List<Mezua>) [cite: 3114]
    private List<Mezua> mezuak;

    public TxatModel() {
        // ArrayList da List interfazearen inplementazio ohikoena [cite: 3090]
        mezuak = new ArrayList<>();
    }

    /**
     * Metodo hau 'synchronized' da, hari desberdinetatik (sarea, GUI)
     * aldi berean deitua izan daitekeelako[cite: 2944, 2950].
     */
    public synchronized void gehituMezua(Mezua m) {
        mezuak.add(m);
    }

    public synchronized List<Mezua> getMezuak() {
        // Zerrenda berri bat itzultzen dugu, kanpotik inork
        // gure jatorrizko zerrenda aldatu ez dezan.
        return new ArrayList<>(mezuak);
    }
}