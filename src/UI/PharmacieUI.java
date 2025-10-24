package UI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PharmacieUI extends JFrame {

    //declaration des attributs
    private JLabel lNom,lPrix,lQuantite,lTotal,lPayer,lReste;
    private JTextField tNom,tPrix,tTotal,tPayer,tReste;
    private JSpinner sQuantite;
    private JButton bEnregistrer;
    private JTable table;
    private DefaultTableModel model;
    private SpinnerNumberModel model1;
    public JPanel container = new JPanel();

    //le constructeur
    public PharmacieUI(){
        this.setTitle("");
        this.setSize(600,500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(container);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        initcomportement();
        this.setVisible(true);
    }

    private void initcomportement() {
        container.setLayout(null);

        JPanel Haut = new JPanel();
        Haut.setBounds(10,10,565,50);
        Haut.setBorder(BorderFactory.createLineBorder(Color.BLACK,2,true));

        JLabel Title = new JLabel("GESTION DE PHARMACIE");
        Title.setBounds(150,10,350,30);
        Title.setFont(new Font("Timesman",Font.BOLD,25));
        Title.setForeground(Color.BLUE);
        Haut.add(Title);
        container.add(Haut);

        JPanel Centre = new JPanel();
        Centre.setBounds(10,70,565,180);
        Centre.setBorder(BorderFactory.createLineBorder(Color.BLACK,2,true));

        lNom = new JLabel("Nom :");
        lNom.setBounds(20,90,70,20);
        lNom.setForeground(Color.BLACK);
        container.add(lNom);

        tNom = new JTextField(15);
        tNom.setBounds(120,90,150,25);
        container.add(tNom);

        lPrix = new JLabel("Prix :");
        lPrix.setBounds(20,125,70,20);
        lPrix.setForeground(Color.BLACK);
        container.add(lPrix);

        tPrix = new JTextField(15);
        tPrix.setBounds(120,125,150,25);
        container.add(tPrix);

        lQuantite = new JLabel("Quantite :");
        lQuantite.setBounds(20,160,70,20);
        lQuantite.setForeground(Color.BLACK);
        container.add(lQuantite);

        SpinnerNumberModel model1 = new SpinnerNumberModel(1,1,100,1);
        //J'initialise le JSinner avec le model
        sQuantite = new JSpinner(model1);
        //utiliser un NumberEditor pour restreindre les saisies
        JSpinner.NumberEditor editor = new JSpinner.NumberEditor(sQuantite);
        sQuantite.setEditor(editor);
        container.add(sQuantite);

        lTotal = new JLabel("Total :");
        lTotal.setBounds(320,90,70,20);
        lTotal.setForeground(Color.BLACK);
        container.add(lTotal);

        tTotal = new JTextField(15);
        tTotal.setBounds(400,90,150,25);
        tTotal.setBackground(Color.BLACK);
        tTotal.setForeground(Color.RED);
        container.add(tTotal);

        lPayer = new JLabel("Payer :");
        lPayer.setBounds(320,125,70,20);
        lPayer.setForeground(Color.BLACK);
        container.add(lPayer);

        tPayer = new JTextField(15);
        tPayer.setBounds(400,125,150,25);
        tPayer.setBackground(Color.GREEN);
        tPayer.setForeground(Color.BLACK);
        container.add(tPayer);

        lReste = new JLabel("Reste :");
        lReste.setBounds(320,160,70,20);
        lReste.setForeground(Color.BLACK);
        container.add(lReste);

        tReste = new JTextField(15);
        tReste.setBounds(400,160,150,25);
        tReste.setBackground(Color.LIGHT_GRAY);
        tReste.setForeground(Color.WHITE);
        container.add(tReste);

        bEnregistrer = new JButton("Enregistrer");
        bEnregistrer.setBounds(400,195,150,30);
        container.add(bEnregistrer);

        container.add(Centre);

        model = new DefaultTableModel(new String[]{"Code","Nom","Prix","Qte","Total","Payer","Reste"},0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10,260,565,195);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.BLACK,2,true));
        container.add(scrollPane);
    }
}
