package suma;

/**
 * 
 * @author Martínez Adriani Manuel Alejandro 4IV11
 */

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Suma extends JFrame {
    
    private JPanel fondo;
    private JLabel titulo;
    private JTextField campo1;
    private JTextField campo2;
    private JButton sumar;
    private JLabel resultado;
    
    public Suma() {
        setTitle("Sumar dos números");
        setSize(675, 450);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        fondo = new JPanel();
        fondo.setSize(675, 450);
        fondo.setBackground(new Color(255, 255, 175));
        fondo.setLayout(null);
        
        titulo = new JLabel();
        titulo.setText("Sumar números");
        titulo.setBounds(0, 0, 675, 45);
        titulo.setFont(titulo.getFont().deriveFont(24.0f));
        titulo.setForeground(Color.BLACK);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        
        campo1 = new JTextField();
        campo1.setBounds((675 - 185) / 2, 100, 185, 35);
        
        campo2 = new JTextField();
        campo2.setBounds((675 - 185) / 2, 175, 185, 35);
        
        sumar = new JButton();
        sumar.setText("Sumar");
        sumar.setBounds((675 - 90) / 2, 250, 90, 30);
        
        resultado = new JLabel();
        resultado.setText("");
        resultado.setHorizontalAlignment(SwingConstants.CENTER);
        resultado.setBounds(0, 300, 675, 35);
        resultado.setFont(resultado.getFont().deriveFont(19.0f));
        
        add(fondo);
        
        fondo.add(titulo);
        fondo.add(campo1);
        fondo.add(campo2);
        fondo.add(sumar);
        fondo.add(resultado);
        
        sumar.addActionListener(evt -> sumarActionPerformed(evt));
    }
    
    private void sumarActionPerformed(ActionEvent evt) {
        try {
            int n1 = Integer.parseInt(campo1.getText());
            int n2 = Integer.parseInt(campo2.getText());
            int suma = n1 + n2;
            
            String mensaje = n1 + " + " + n2 + " = " + suma;
            resultado.setText(mensaje);
            
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "¡Error de formato!");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Suma().setVisible(true);
            }
        });
    }
}

