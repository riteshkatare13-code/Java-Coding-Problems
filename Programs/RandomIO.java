import java.io.*;

class RandomIO{
	public static void main(String args[]){
		RandomAccessFile file = null;
		char[] name = {'R','A','J',' ','M','A','L','V','I','Y','A','\n'};
		try{
			file = new RandomAccessFile("C:/Programs/DATA_1.txt","rw");
			file.writeChar('R');
			file.writeInt(349);
			file.writeDouble(45.4);
			file.write(new String(name).getBytes());
			file.seek(0);
			System.out.println(file.readChar());
			System.out.println(file.readInt());
			System.out.println(file.readDouble());
			file.seek(file.length());
			file.writeBoolean(false);
			file.seek(5);
			System.out.println(file.readBoolean());
			file.close();
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
}