package Ejemplo4;
import java.io.*;
import java.net.*;
public class TestFile04 {
	public static void main(String[] args) {
		String nombreOrigen  = "https://www.uceva.edu.co/";
		String nombreDestino ="ResultadoEjemplo4.txt";
		URL              fr = null;
		FileOutputStream fw = null;
		try {
			fr = new URL(nombreOrigen);
			fw = new FileOutputStream(nombreDestino);
		}catch(FileNotFoundException x) {
			System.err.println("Error: archivo no existe");
			System.err.println(x.getMessage());
			System.exit(0);
		}//catch
		catch(IOException x) {
			System.err.println("Error de IO: " + x.getMessage());
			System.exit(0);
		}//catch

		try {
			BufferedInputStream  in  = new BufferedInputStream(fr.openStream());
			BufferedOutputStream out = new BufferedOutputStream(fw);
			byte[] arr = new byte[2048]; // Tamaño del buffer asumido
			
			while(true) {
				int tamaño = in.read(arr,0,arr.length);
				if(tamaño==-1) break;
				out.write(arr,0,tamaño);
			}//while
			out.flush();
			out.close();
		}//try
		catch(IOException x) {
			System.err.println("Error de IO: " + x.getMessage());
			System.exit(0);
		}//catch
	}//main
}//TestFile04


