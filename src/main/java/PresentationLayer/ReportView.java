package PresentationLayer;

import javax.swing.*;

public class ReportView extends JFrame{
    private JPanel jpanel;
    private JTextField tH1;
    private JTextField tH2;
    private JTextField tD1;
    private JTextField tD2;
    private JButton btnGenerate;
    private JTextField tNo;

    public ReportView(){
        setContentPane(jpanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,300);

    }
}
