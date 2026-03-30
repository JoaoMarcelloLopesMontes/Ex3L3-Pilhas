package view;
import javax.swing.JOptionPane;

import controller.Controller;
public class Main {
	public static void main(String args[]) {
		Controller c = new Controller();
		String texto;
		texto = JOptionPane.showInputDialog("Digite uma palavra para verificação de palindromo");
		c.InvertePalavra(texto);
	}
}
