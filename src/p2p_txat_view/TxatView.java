package p2p_txat_view;

import p2p_txat_model.TxatModel;
import java.net.Socket; 
import java.io.IOException; 
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; // Gertaeren kudeaketa [cite: 2847]
import javax.swing.JButton;
import javax.swing.JFrame; // Leiho nagusia [cite: 2540]
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import p2p_txat_controller.TxatKontrolatzailea;
import p2p_txat_model.Mezua;

// JFrame-tik heredatzen dugu gure leiho pertsonalizatua sortzeko [cite: 1096]
public class TxatView extends JFrame {

    private TxatKontrolatzailea kontrolatzailea;

    // Swing osagaiak [cite: 2526]
    private JTextArea txatArea;
    private JTextField mezuInput;
    private JButton bidaliBotoia;

    public TxatView(TxatKontrolatzailea k) {
        this.kontrolatzailea = k;
        sortuEtaErakutsiGUI();
    }

    private void sortuEtaErakutsiGUI() {
        setTitle("P2P Txata");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Leihoa ixtean programa amaitu [cite: 2541]
        
        // BorderLayout erabiliko dugu osagaiak kokatzeko [cite: 2761]
        setLayout(new BorderLayout());

        txatArea = new JTextArea();
        txatArea.setEditable(false);
        // JScrollPane bat gehitzen dugu testu-areak scroll-barrak izan ditzan [cite: 2609]
        add(new JScrollPane(txatArea), BorderLayout.CENTER); // Erdigunean [cite: 2769]

        // Beheko panela (inputa eta botoia)
        JPanel behekoPanela = new JPanel(new BorderLayout());
        mezuInput = new JTextField();
        bidaliBotoia = new JButton("Bidali");

        behekoPanela.add(mezuInput, BorderLayout.CENTER);
        behekoPanela.add(bidaliBotoia, BorderLayout.EAST);

        add(behekoPanela, BorderLayout.SOUTH); // Behean [cite: 2765]

        // Gertaeren kudeatzailea (Event Listener) [cite: 2827]
        // Botoiari klik egitean gertatuko dena definitzen dugu
        bidaliBotoia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Erabiltzaileak botoia sakatzean, kontrolatzaileari deitzen diogu
                kontrolatzailea.bidaliMezua(mezuInput.getText());
                mezuInput.setText(""); // Input-a garbitu
            }
        });

        pack(); // Osagaiak beren tamaina egokira doitzen ditu [cite: 2546]
        setSize(500, 400);
        setVisible(true); // Leihoa ikusgai jarri [cite: 2547]
    }

    /**
     * Modeloko datuekin interfazea eguneratzeko metodoa.
     * KONTUZ: Metodo hau beti Swing-en hari nagusitik (EDT)
     * deitu behar da! [cite: 2551]
     */
    public void eguneratuTxata(TxatModel modela) {
        // StringBuilder erabiltzea String-ak kateatzea baino eraginkorragoa da [cite: 3027]
        StringBuilder sb = new StringBuilder();
        
        // 'Enhanced for-loop' bilduma bat zeharkatzeko [cite: 3058]
        for (Mezua m : modela.getMezuak()) {
            sb.append(m.toString()).append("\n");
        }
        txatArea.setText(sb.toString());
    }
}