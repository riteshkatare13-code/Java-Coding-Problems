import java.io.*;

class ReadWritePrimitive{
	public static void main(String args[]){
		File Primitive = new File("prim.dat");
		FileOutputStream fos = new FileOutputStream(Primitive);
		DataOutputStream dos = new DataOutputStream();
		
		dos.WriteInt(1999);
		dos.WriteDouble(199.9);
		dos.WriteBoolean(false);
		dos.WriteChar('X');
		dos.close();
		fos.close();
		
		FileInputStream fis = new FileInputStream(Primitive);
		DataInputStream dis = new DataInputStream();
		System.out.println(dis.ReadInt());
		System.out.println(dis.ReadDouble());
		System.out.println(dis.ReadBoolean());
		System.out.println(dis.ReadChar());
		
		dis.close();
		fis.close();
	}
}