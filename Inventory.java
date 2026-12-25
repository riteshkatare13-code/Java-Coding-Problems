import java.util.*;
import java.io.*;
class Inventory{
	static DataInputStream din = new DataInputStream(System.in);
	static StringTokenizer st;
public static void main(String args[]) throws IOException
{
	DataOutputStream dos = new  DataOutputStream(new FileOutputStream("C:/Programs/invent.txt"));
	System.out.println("Enter Code Number : ");
	st = new StringTokenizer(din.readLine());
	int code = Integer.parseInt(st.nextToken());
	System.out.println("Enter Number Of Items : ");
	st = new StringTokenizer(din.readLine());
	int items = Integer.parseInt(st.nextToken());
	System.out.println("Enter Cost : ");
	st = new StringTokenizer(din.readLine());
	double cost = new Double(st.nextToken());
	dos.writeInt(code);
	dos.writeInt(items);
	dos.writeDouble(cost);
	dos.close();
	DataInputStream dis = new DataInputStream(new FileInputStream("C:/Programs/invent.txt"));
	int CodeNumber = dis.readInt();
	int TotalItems = dis.readInt();
	double itemcost = dis.readDouble();
	double TotalCost = TotalItems*itemcost;
	dis.close();
	System.out.println();
	
	System.out.println("Code Number is : "+CodeNumber);
	System.out.println("Total Items : "+TotalItems);
	System.out.println("Item Cost : "+itemcost);
	System.out.println("Total Cost is : "+TotalCost);
}
}	