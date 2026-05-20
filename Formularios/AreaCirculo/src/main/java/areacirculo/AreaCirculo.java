package areacirculo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;

/**
 *
 * @author Martínez Adriani Manuel Alejandro 4IV11
 */

public class AreaCirculo extends JFrame {
    
    private JPanel fondo;
    private JLabel titulo;
    private JLabel instruccion;
    private JTextField radio;
    private JButton calcular;
    private JLabel resultado;
    
    public AreaCirculo() {
        setTitle("Calcular área de un círculo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(675, 450);
        setLocationRelativeTo(null);
        setVisible(true);
        
        fondo = new JPanel();
        fondo.setSize(675, 450);
        fondo.setBackground(Color.darkGray);
        fondo.setLayout(null);
        
        titulo = new JLabel();
        titulo.setBounds(0, 0, 675, 50);
        titulo.setText("Calcular el área de un círculo");
        titulo.setForeground(Color.WHITE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(21.0f));
        
        instruccion = new JLabel();
        instruccion.setText("Ingrese el radio de su círculo");
        instruccion.setBounds(0, 80, 675, 35);
        instruccion.setForeground(Color.WHITE);
        instruccion.setFont(instruccion.getFont().deriveFont(15.0f));
        instruccion.setFont(instruccion.getFont().deriveFont(Font.PLAIN));
        instruccion.setHorizontalAlignment(SwingConstants.CENTER);
        
        radio = new JTextField();
        radio.setBounds((675 - 250) / 2, 150, 250, 25);
        
        calcular = new JButton();
        calcular.setText("Calcular área");
        calcular.setBounds((675 - 115) / 2, 220, 115, 20);
        
        resultado = new JLabel();
        resultado.setText("");
        resultado.setFont(resultado.getFont().deriveFont(19.0f));
        resultado.setFont(resultado.getFont().deriveFont(Font.BOLD));
        resultado.setBounds(0, 270, 675, 35);
        resultado.setForeground(Color.WHITE);
        resultado.setHorizontalAlignment(SwingConstants.CENTER);
        
        add(fondo);
        
        fondo.add(titulo);
        fondo.add(instruccion);
        fondo.add(radio);
        fondo.add(calcular);
        fondo.add(resultado);
        
        calcular.addActionListener(evt -> calcularActionPerformed(evt));
    }
    
    private void calcularActionPerformed(ActionEvent evt) {
        try {
            double radioCir = Double.parseDouble(radio.getText());
            double PI = Math.PI;

            double areaCir = PI * Math.pow(radioCir, 2);
            resultado.setText("Área del Círculo = " + areaCir);
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "¡Error de formato!");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                AreaCirculo ventana = new AreaCirculo();
                ventana.setVisible(true);
            }
        });
    }
}

