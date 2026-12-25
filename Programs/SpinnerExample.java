import javax.swing.*;
public class SpinnerExample{
	public static void main(String args[]){
		JFrame fr = new JFrame("Spinner Example");
		SpinnerNumberModel value = new SpinnerNumberModel(5, 0, 10, 1);
		JSpinner spnr = new JSpinner(value);
		spnr.setBounds(100, 100, 80, 30);
		fr.add(spnr);
		fr.setSize(300, 300);
		fr.setLayout(null);
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setVisible(true);
	}
}