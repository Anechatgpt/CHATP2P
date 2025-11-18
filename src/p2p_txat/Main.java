package p2p_txat;

import javax.swing.SwingUtilities;
import p2p_txat_view.TxatView;
import p2p_txat_controller.TxatKontrolatzailea;
import p2p_txat_model.TxatModel;

public class Main {

    /**
     * Aplikazioaren sarrera-puntua 
     */
    public static void main(String[] args) {
        
        // Aplikazioa nola erabili:
        // java -jar TxatP2P.jar [erabiltzaileIzena] [portua] (beste baten zain egoteko)
        // java -jar TxatP2P.jar [erabiltzaileIzena] [portua] [kideHost] [kidePortua] (beste bati konektatzeko)
        
        if (args.length < 2) {
            System.out.println("Erabilera: java -jar TxatP2P.jar <izena> <portua> [<kideHost> <kidePortua>]");
            System.exit(1); // Programatik irten [cite: 3019]
        }

        String izena = args[0];
        int portua = Integer.parseInt(args[1]); // String -> int [cite: 3006]

        // Swing aplikazio guztiak EDT-an abiarazi behar dira [cite: 2551]
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // 1. MVC osagaiak sortu
                TxatModel modela = new TxatModel();
                TxatKontrolatzailea kontrolatzailea = new TxatKontrolatzailea(modela, izena);
                TxatView view = new TxatView(kontrolatzailea);
                
                // 2. Kontrolatzaileari bistaren erreferentzia eman
                kontrolatzailea.setView(view);
                
                // 3. Zerbitzariaren haria hasi (beti entzuten)
                kontrolatzailea.hasiZerbitzaria(portua);
                
                // 4. (Aukerakoa) Beste kide bati konektatu
                if (args.length == 4) {
                    String kideHost = args[2];
                    int kidePortua = Integer.parseInt(args[3]);
                    kontrolatzailea.konektatuKidera(kideHost, kidePortua);
                }
            }
        });
    }
}