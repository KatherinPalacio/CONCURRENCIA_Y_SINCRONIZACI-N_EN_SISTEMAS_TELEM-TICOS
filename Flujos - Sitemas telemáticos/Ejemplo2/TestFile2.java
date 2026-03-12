package Ejemplo2;
import java.io.*;
public class TestFile2 {
	public static void main(String[] args) {
		String nombreOrigen  = "Ejemplo1.txt";
		String nombreDestino = "Ejemplo2.txt";
		FileReader fr = null;
		FileWriter fw = null;
		try {
			fr = new FileReader(nombreOrigen);
			fw = new FileWriter(nombreDestino);
		}catch(FileNotFoundException x) {
			System.err.println("Error: archivo no existe");
			System.err.println(x.getMessage());
			System.exit(0);
		}//catch
		catch(IOException x) {
			System.err.println("Error de IO: " + x.getMessage());
			System.exit(0);
		}//catch

        BufferedReader in = new BufferedReader(fr);
		BufferedWriter bw = new BufferedWriter(fw);
		PrintWriter   out = new PrintWriter(bw);
		while(true) {
			try {
				String linea = in.readLine();
				if(linea==null) break;
				out.println(linea);
			}//try
			catch(IOException x) {
				System.err.println("Error de IO: " + x.getMessage());
				System.exit(0);
			}//catch
		}//while
		out.flush();
		out.close();
	}//main
}//TestFile02

