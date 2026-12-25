import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class ToolBarExample2 extends JPanel implements ActionListener{
	JMenuBar mb;
	JMenu file;
	JMenuItem open;
	JToolBar tb;
	JButton btn;
	JTextArea ta;
	JComboBox cb;
	JLabel lb;
	ToolBarExample2(){
		file = new JMenu("File");
		open = new JMenuItem("Open File");
		open.addActionListener(this);
		mb = new JMenuBar();
		file.add(open);
		mb.add(file);
		btn = new JButton("Action");
		btn.setBackground(Color.RED);
		btn.setForeground(Color.WHITE);
		btn.addActionListener(this);
		String city[] = {"Delhi", "Maharashtra", "Haryana", "Uttar Pradesh"};
		cb = new JComboBox(city);
		cb.addActionListener(this);
		lb = new JLabel("Select a state", SwingConstants.CENTER);
		lb.setFont(new Font("Arial", Font.BOLD, 20));
		tb = new JToolBar();
		tb.add(mb);
		tb.add(btn);
		tb.add(cb);
		ta = new JTextArea();
		add(lb);
		add(ta);
		add(tb);
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == open){
			JFileChooser fc = new JFileChooser();
			int i = fc.showOpenDialog(this);
			if(i == JFileChooser.APPROVE_OPTION){
				File f = fc.getSelectedFile();
				String filepath = f.getPath();
				try{
					BufferedReader br = new BufferedReader(new FileReader(filepath));
					String s1 = "";
					StringBuilder s2 = new StringBuilder(); 
					while((s1 = br.readLine()) != null){
						s2.append(s1).append("\n");
					}
					br.close();
                    ta.setText(s2.toString());
				}catch(Exception ex){
					ex.printStackTrace();
				}
			}
		}else if(e.getSource() == btn){
			for(int i = 0; i<50; i++){
				JOptionPane.showMessageDialog(this, "Danger Virus Detected...!");
			}
		}else if(e.getSource() == cb){
			String nm = (String) cb.getSelectedItem();
			if("Delhi".equals(nm)){
				lb.setText("Congratulation..! Your State is Delhi");
				lb.setForeground(new Color(233, 56, 189));
			}else if("Maharashtra".equals(nm)){
				lb.setText("Congratulation..! Your State is Maharashtra");
				lb.setForeground(Color.green);
			}else if("Haryana".equals(nm)){
				lb.setText("Congratulation..! Your State is Haryana");
				lb.setForeground(new Color(90, 124, 255));
			}else if("Uttar Pradesh".equals(nm)){
				lb.setText("Congratulation..! Your State is Uttar Pradesh");
				lb.setForeground(new Color(90, 167, 249));
			}
		}
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("A Frame wtih ToolBar 2");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setLayout(new GridBagLayout());
		fr.add(new ToolBarExample2());
		fr.setSize(500, 500);
		fr.setVisible(true);
	}
}