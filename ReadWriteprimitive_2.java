import java.io.*;

class ReadWritePrimitive_2{
	public static void main(String args[]){
		try{
			File Primitive = new File("C:/Programs/Data.txt");
		    FileOutputStream fos = new FileOutputStream(Primitive);
		    DataOutputStream dos = new DataOutputStream(fos);
		    dos.writeInt(1489);
		    dos.writeDouble(100.00);
		    dos.writeBoolean(true);
		    dos.writeChar('R');
		    dos.close();
		    fos.close();
		
		    FileInputStream fis = new FileInputStream(Primitive);
		    DataInputStream dis = new DataInputStream(fis);
		    System.out.println(dis.readInt());
		    System.out.println(dis.readDouble());
		    System.out.println(dis.readBoolean());
		    System.out.println(dis.readChar());
		    dis.close();
		    fis.close();
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}	
}
