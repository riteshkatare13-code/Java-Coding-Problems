import java.io.*;

class SequenceBuffer{
	public static void main(String args[]){
		try{
			FileInputStream file1 = null;
		    FileInputStream file2 = null;
		    SequenceInputStream file = null;
		    file1 = new FileInputStream("C:/Programs/Bharat.txt");
		    file2 = new FileInputStream("C:/Programs/Hindustan.txt");
		    file = new 	SequenceInputStream(file1, file2);
		    BufferedInputStream inbuffer = new BufferedInputStream(file);
		    BufferedOutputStream outbuffer = new BufferedOutputStream(System.out);
		    int ch;
		    while((ch = inbuffer.read()) != -1){
				outbuffer.write((char) ch);
			}
		    inbuffer.close();
		    outbuffer.close();
		    file1.close();
		    file2.close();
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
}