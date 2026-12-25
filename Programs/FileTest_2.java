import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

class FileTest_2{
	public static void main(String args[]){
		File fileToCheck;
		if(args.length > 0){
			for(String filename : args){
				fileToCheck = new File(filename);
				getPaths(fileToCheck);
				getInfo(fileToCheck);
				System.out.println("---------------------------------");
			}
		}else{
			System.out.println("Usage : Java file test <filename(s)>");
		}
	}
	public static void getPaths(File f){
		System.out.println("Name : "+f.getName());
		System.out.println("Path : "+f.getPath());
		System.out.println("Parent : "+f.getParent());
	}
	public static void getInfo(File f){
		if(f.exists()){
			System.out.print("File exists");
			System.out.println("Readable : " + f.canRead());
			System.out.println("Writable : " + f.canWrite());
			System.out.println("Is this a File ? : " + f.isFile());
			System.out.println("Is this a Directory ? : " + f.isDirectory());
			String lastModified = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(f.lastModified()));
			System.out.println("File is last modified : " + lastModified);
			System.out.println("File is " + f.length() + "bytes");
		}else{
			System.out.println("File does not exist");
		}
	}
}