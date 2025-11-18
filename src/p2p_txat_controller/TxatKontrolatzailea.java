package p2p_txat_controller;

import java.net.Socket;      
import java.io.IOException;   
import java.util.List;
import java.util.ArrayList;
import javax.swing.SwingUtilities; // Ezinbestekoa Swing hari batean ez dauden deietarako [cite: 2551]
import p2p_txat_view.TxatView;
import p2p_txat_model.TxatModel;
import p2p_txat_model.Mezua;

public class TxatKontrolatzailea {

    private TxatModel model;
    private TxatView view;
    private String erabiltzaileIzena;

    // Kudeatu konektatuta dauden kide guztiak
    // 'synchronized' behar da hari desberdinetatik atzitzen delako
    private List<KideKudeatzailea> kideak = new ArrayList<>();

    public TxatKontrolatzailea(TxatModel m, String erabiltzaileIzena) {
        this.model = m;
        this.erabiltzaileIzena = erabiltzaileIzena;
    }

    public void setView(TxatView b) {
        this.view = b;
    }

    /**
     * Zerbitzariaren haria abiarazten du.
     */
    public void hasiZerbitzaria(int portua) {
        SareZerbitzaria zerbitzaria = new SareZerbitzaria(this, portua);
        new Thread(zerbitzaria).start(); // Haria hasi [cite: 2914]
    }
    
    /**
     * Beste kide batera konektatzen saiatzen da.
     * (Hau sinplifikazio bat da; normalean hau ere hari batean egingo litzateke)
     */
    public void konektatuKidera(String host, int portua) {
        try {
            System.out.println(host + ":" + portua + " helbidera konektatzen...");
            Socket socket = new Socket(host, portua);
            KideKudeatzailea kidea = new KideKudeatzailea(socket, this);
            new Thread(kidea).start();
            gehituKidea(kidea);
            System.out.println("Konektatuta!");
        } catch (IOException e) {
            System.err.println("Ezin izan da konektatu: " + e.getMessage());
        }
    }

    /**
     * Bistatik datorren deia: erabiltzaileak mezu bat bidali nahi du.
     */
    public void bidaliMezua(String testua) {
        if (testua.isEmpty()) return;

        Mezua mezua = new Mezua(erabiltzaileIzena, testua);
        
        // 1. Mezua eredu lokalean gorde
        model.gehituMezua(mezua);
        
        // 2. Mezua konektatutako kide guztiei bidali (broadcast)
        // 'synchronized' blokea, 'kideak' zerrenda babesteko [cite: 2956]
        synchronized (kideak) {
            for (KideKudeatzailea kidea : kideak) {
                kidea.bidaliMezua(mezua);
            }
        }
        
        // 3. Bista eguneratu
        // Ez dugu invokeLater behar, hau jada Bistaren hari nagusitik dator
        // (botoiaren ActionListener-etik)
        view.eguneratuTxata(model);
    }

    /**
     * Sareko hari batetik datorren deia: mezu bat jaso da.
     */
    public void jasoMezua(Mezua mezua) {
        // 1. Mezua ereduan gorde
        model.gehituMezua(mezua);
        
        // 2. Bista eguneratu.
        // KONTUZ! Hau sareko hari batetik (KideKudeatzailea) deitzen da.
        // Swing-eko osagaiak (JTextArea) ezin dira hari horretatik zuzenean aldatu.
        // Horretarako SwingUtilities.invokeLater erabili behar dugu[cite: 2551].
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                view.eguneratuTxata(model);
            }
        });
    }
    
    // Metodo sinkronizatuak zerrenda kudeatzeko [cite: 2949]
    public synchronized void gehituKidea(KideKudeatzailea k) {
        kideak.add(k);
    }

    public synchronized void kideaEzabatu(KideKudeatzailea k) {
        kideak.remove(k);
    }
}