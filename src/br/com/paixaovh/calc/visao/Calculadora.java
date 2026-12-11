package br.com.paixaovh.calc.visao;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;

@SuppressWarnings("serial")
public class Calculadora extends JFrame{
		
	public Calculadora() {
		
		organizarLayuot();
		
		// Definir tamanho da aplicação.
		setSize(232, 322);
		// Terminar operação ao clicar no X
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		// Abrir aplicação no centro da tela
		setLocationRelativeTo(null);
		// Tela Visivel
		setVisible(true);
	}
	
	private void organizarLayuot() {
		setLayout(new BorderLayout());
		
		Display display = new Display();
		//Definir local e dimensão do display
		display.setPreferredSize(new Dimension(233, 60));
		add(display, BorderLayout.NORTH);
		
		Teclado teclado = new Teclado();
		add(teclado, BorderLayout.CENTER);
		
	}

	public static void main(String[] args) {
		new Calculadora();
	}
}
