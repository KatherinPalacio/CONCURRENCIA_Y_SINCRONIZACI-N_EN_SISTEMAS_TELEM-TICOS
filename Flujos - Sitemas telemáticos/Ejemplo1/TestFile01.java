package Ejemplo1;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
public class TestFile01 {
	public static void main(String[] args) {
		String nombreArchivo = "Ejemplo1.txt";
		FileReader fr = null;
		try {
			fr = new FileReader(nombreArchivo);
		}catch(FileNotFoundException x) {
			System.err.println("Error: archivo no existe");
			System.err.println(x.getMessage());
			System.exit(0);
		}//catch
		BufferedReader in = new BufferedReader(fr);
		while(true) {
			try {
				String linea = in.readLine();
				
				if(linea==null) break;
				System.out.println(linea);
			}//try
			catch(IOException x) {
				System.err.println("Error de IO: " + x.getMessage());
				System.exit(0);
			}//catch
		}//while
	}//main
}//TestFile01

