package unbosque.edu.co;

import unbosque.edu.co.view.PricingAppUI;

import javax.swing.*;

public class App {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(PricingAppUI::new);
	}

}
