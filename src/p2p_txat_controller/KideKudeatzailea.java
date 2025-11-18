package p2p_txat_controller;

import java.io.IOException;
import java.io.ObjectInputStream; // Objektuak irakurtzeko [cite: 942]
import java.io.ObjectOutputStream; // Objektuak idazteko [cite: 942]
import java.net.Socket;
import p2p_txat_model.Mezua;

public class KideKudeatzailea implements Runnable {

    private Socket socket;
    private TxatKontrolatzailea kontrolatzailea;
    private ObjectOutputStream outputStream;
    private ObjectInputStream inputStream;

    public KideKudeatzailea(Socket s, TxatKontrolatzailea k) {
        this.socket = s;
        this.kontrolatzailea = k;
    }

    @Override
    public void run() {
        // Stream-ak sortu, try-with-resources erabiliz
        try (
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream())
        ) {
            this.outputStream = out;
            this.inputStream = in;

            // Etengabe mezuak irakurtzen saiatu
            while (true) {
                // readObject() metodoa blokeatzen da datuak iritsi arte [cite: 946]
                Mezua mezua = (Mezua) inputStream.readObject();
                
                // Mezua jaso denean, kontrolatzaileari pasatzen diogu
                kontrolatzailea.jasoMezua(mezua);
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Kidea deskonektatu da: " + socket.getInetAddress());
            kontrolatzailea.kideaEzabatu(this); // Deskonektatzean, zerrendatik kendu
        }
    }

    /**
     * Kide honi mezu bat bidaltzen dio.
     */
    public void bidaliMezua(Mezua mezua) {
        if (outputStream != null) {
            try {
                outputStream.writeObject(mezua); // Objektua idatzi [cite: 948]
                outputStream.flush(); // Buffer-a hustu [cite: 856]
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}