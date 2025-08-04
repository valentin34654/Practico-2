package Practico2;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;


public class ventana extends JFrame{
	
	JPanel panel = new JPanel();

	public ventana() {
		//this.setSize(100,50);
		setBounds(100,300,700,600);
		setTitle("Registrar Usuario");
		setLocationRelativeTo(null);
		setMinimumSize(new Dimension(200,200));
		Etiqueta();
		Panel1();
		CjTexto();
		Boton();
		ROL();
	
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
	public void Panel1() {
		setSize(700,600);
		panel.setLayout(null);
		this.getContentPane().add(panel);
		
		
	}
	public void Etiqueta() {
		JLabel Etiqueta1 = new JLabel("Nombre");
		JLabel Etiqueta2 = new JLabel("Apellido");
		JLabel Etiqueta3 = new JLabel("Cedula");
		JLabel Etiqueta4 = new JLabel("Edad");
		JLabel Etiqueta5 = new JLabel("ROL");
		
		Etiqueta1.setBounds(10, 10, 300, 25);
		Etiqueta2.setBounds(10, 20, 300, 50);
		Etiqueta3.setBounds(10, 30, 300, 75);
		Etiqueta4.setBounds(10, 40, 300, 100);
		Etiqueta5.setBounds(10, 50, 300, 125);
		
		panel.add(Etiqueta5);
		panel.add(Etiqueta4);
		panel.add(Etiqueta3);
		panel.add(Etiqueta2);
		panel.add(Etiqueta1);
	}
	public void CjTexto() {
		JTextPane cjTex1= new JTextPane();
		JTextPane cjTex2= new JTextPane();
		JTextPane cjTex3= new JTextPane();
		JTextPane cjTex4= new JTextPane();
		
		cjTex1.setBounds(75, 10, 100, 18);
		cjTex2.setBounds(75, 33, 100, 18);
		cjTex3.setBounds(75, 58, 100, 18);
		cjTex4.setBounds(75, 82, 100, 18);
		
		panel.add(cjTex1);
		panel.add(cjTex2);
		panel.add(cjTex3);
		panel.add(cjTex4);
	}
	public void Boton() {
		JButton boton = new JButton("Registrar");
		boton.setBounds(75, 150, 100, 15);
		panel.add(boton);
		
	}
	public void ROL() {
		String[] sexo = { "Masculino", "Femenino" };
		JComboBox<String> rol = new JComboBox<>(sexo);
		rol.setBounds(75, 108, 100, 18);
		panel.add(rol);
		
		
	}

}
