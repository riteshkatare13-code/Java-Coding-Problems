import javax.swing.*;
import java.awt.*;

public class TableExample{
	JFrame fr;
	TableExample(){
		fr = new JFrame();
		Font myf = new Font("Arial", Font.BOLD, 15);
		String data[][] = {
		    {"A101", "Rahul", "$3600"},
		    {"A102", "Sumit", "$4500"},
		    {"A103", "Suman", "$1300"}
		};
		String column[] = {"Emp_ID", "Name", "Salary"};
        JTable jt = new JTable(data, column);
		jt.setFont(myf);
        jt.setBounds(30, 40, 200, 300);
        JScrollPane sp = new JScrollPane(jt);
		jt.setFillsViewportHeight(true);
        fr.add(sp);
        fr.setSize(400, 200);
        fr.setVisible(true);
	}
    public static void main(String args[]){
        new TableExample();
	}
}	