package p2p_txat_controller;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

// Runnable interfazea inplementatzen du hari batean exekutatu ahal izateko 
public class SareZerbitzaria implements Runnable {

    private TxatKontrolatzailea kontrolatzailea;
    private int portua;

    public SareZerbitzaria(TxatKontrolatzailea k, int portua) {
        this.kontrolatzailea = k;
        this.portua = portua;
    }

    @Override
    public void run() {
        // 'run' metodoak du hariaren exekuzio-kodea [cite: 2887]
        System.out.println("Zerbitzaria " + portua + " portuan entzuten...");
        
        // try-with-resources egitura (Java 7+).
        // ServerSocket-a automatikoki ixten du [cite: 1863, 1867]
        try (ServerSocket serverSocket = new ServerSocket(portua)) {
            
            // Etengabeko begizta konexioak onartzeko
            while (true) {
                // accept() metodoa blokeatuta geratzen da konexio bat iritsi arte [cite: 2926]
                Socket kideSocket = serverSocket.accept();
                System.out.println("Bezero berri bat konektatu da: " + kideSocket.getInetAddress());

                // Sortu KideKudeatzaile bat eta hari berri bat hari kudeatzeko
                KideKudeatzailea kideKudeatzailea = new KideKudeatzailea(kideSocket, kontrolatzailea);
                
                // Hari berri bat sortu eta abiarazi [cite: 2914]
                new Thread(kideKudeatzailea).start(); 
                
                // Gehitu kudeatzailea kontrolatzailearen zerrendara mezuak bidali ahal izateko
                kontrolatzailea.gehituKidea(kideKudeatzailea);
            }

        } catch (IOException e) {
            // Salbuespenen kudeaketa [cite: 1708, 1746]
            System.err.println("Errorea zerbitzarian: " + e.getMessage());
            e.printStackTrace();
        }
    }
}