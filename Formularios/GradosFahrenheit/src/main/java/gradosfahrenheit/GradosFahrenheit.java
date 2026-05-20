package gradosfahrenheit;

/**
 *
 * @author Martínez Adriani Manuel Alejandro 4IV11
 */

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class GradosFahrenheit extends JFrame {
    
    private JPanel fondo;
    private JLabel titulo;
    private JLabel instruccion;
    private JTextField campoGrados;
    private JButton convertir;
    private JLabel resultado;
    
    public GradosFahrenheit() {
        
        setTitle("Convertir Celsius a Fahrenheit");
        setSize(675, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        fondo = new JPanel();
        fondo.setBackground(new Color(95, 25, 20));
        fondo.setSize(675, 450);
        fondo.setLayout(null);
        
        titulo = new JLabel();
        titulo.setText("Conversor de Celsius a Fahrenheit");
        titulo.setForeground(Color.WHITE);
        titulo.setBounds(0, 0, 675, 45);
        titulo.setFont(titulo.getFont().deriveFont(24.0f));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        
        instruccion = new JLabel();
        instruccion.setText("Ingrese grados Celsius");
        instruccion.setForeground(Color.WHITE);
        instruccion.setBounds(0, 100, 675, 35);
        instruccion.setFont(instruccion.getFont().deriveFont(18.0f));
        instruccion.setHorizontalAlignment(SwingConstants.CENTER);
        instruccion.setFont(instruccion.getFont().deriveFont(Font.PLAIN));
        
        campoGrados = new JTextField();
        campoGrados.setBounds((675 - 150) / 2, 150, 150, 25);
        
        convertir = new JButton();
        convertir.setText("Convertir");
        convertir.setBounds((675 - 100) / 2, 225, 100, 25);
        
        resultado = new JLabel();
        resultado.setText("");
        resultado.setForeground(Color.WHITE);
        resultado.setFont(resultado.getFont().deriveFont(21.0f));
        resultado.setBounds(0, 300, 675, 35);
        resultado.setHorizontalAlignment(SwingConstants.CENTER);
        
        add(fondo);
        
        fondo.add(titulo);
        fondo.add(instruccion);
        fondo.add(campoGrados);
        fondo.add(convertir);
        fondo.add(resultado);
        
        convertir.addActionListener(evt -> convertirActionPerformed(evt));
    }
    
    private void convertirActionPerformed(ActionEvent evt) {
        try {
            double C = Double.parseDouble(campoGrados.getText());
            double F = C * (9.0/5.0) + 32;
            
            String mensaje = C + " grados Celsius = " + F + " grados Fahrenheit";
            resultado.setText(mensaje);
            
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "¡Error de formato!");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new GradosFahrenheit().setVisible(true);
            }
        });
    }
}

