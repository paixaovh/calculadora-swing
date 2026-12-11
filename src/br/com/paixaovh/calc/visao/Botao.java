package br.com.paixaovh.calc.visao;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;

@SuppressWarnings("serial")
public class Botao extends JButton{
	
	public Botao(String text, Color color) {
		setText(text);
		setFont(new Font("Courier", Font.PLAIN, 25));
		setOpaque(true);
		setBackground(color);
		setForeground(Color.white);
		setBorder(BorderFactory.createLineBorder(color.BLACK));
	}
}
