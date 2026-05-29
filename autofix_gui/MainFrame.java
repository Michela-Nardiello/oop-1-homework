package autofix_gui;

import autofix_controller.Controller;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {

    private JTextField campoNome;
    private JTextField campoTelefono;
    private JButton bottoneAggiungi;
    private JTextArea areaRisultato;

    private Controller controller;

    public MainFrame() {

        controller = new Controller();

        setTitle("AutoFix - Gestione Clienti");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(30, 30, 100, 25);
        add(labelNome);

        campoNome = new JTextField();
        campoNome.setBounds(130, 30, 200, 25);
        add(campoNome);

        JLabel labelTelefono = new JLabel("Telefono:");
        labelTelefono.setBounds(30, 70, 100, 25);
        add(labelTelefono);

        campoTelefono = new JTextField();
        campoTelefono.setBounds(130, 70, 200, 25);
        add(campoTelefono);

        bottoneAggiungi = new JButton("Aggiungi cliente");
        bottoneAggiungi.setBounds(100, 110, 180, 30);
        add(bottoneAggiungi);

        areaRisultato = new JTextArea();
        areaRisultato.setBounds(30, 160, 320, 70);
        areaRisultato.setEditable(false);
        add(areaRisultato);

        bottoneAggiungi.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String nome = campoNome.getText();
                String telefono = campoTelefono.getText();

                controller.aggiungiCliente(nome, telefono);

                areaRisultato.setText("Cliente aggiunto:\n" + controller.getClienti().get(0));
            }
        });

        setVisible(true);
    }
}