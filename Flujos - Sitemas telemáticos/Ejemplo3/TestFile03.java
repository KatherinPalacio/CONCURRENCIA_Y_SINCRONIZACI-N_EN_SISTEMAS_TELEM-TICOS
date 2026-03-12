package Ejemplo3;
import java.io.*;
public class TestFile03 {
	public static void main(String[] args) {
		String nombreOrigen  = "ref.png";
		String nombreDestino = "ref2.png";
		FileInputStream  fr = null;
		FileOutputStream fw = null;
		try {
			fr = new FileInputStream(nombreOrigen);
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

		BufferedInputStream  in  = new BufferedInputStream(fr);
		BufferedOutputStream out = new BufferedOutputStream(fw);
		byte[] arr = new byte[2048]; // Tamaño del buffer asumido
		try {
			while(true) {
				int tamaño = in.read(arr,0,arr.length);
				if(tamaño==-1) break;
				out.write(arr,0,tamaño);
			}
			out.flush();
			out.close();
		}catch(IOException x) {
			System.err.println("Error de IO: " + x.getMessage());
			System.exit(0);
		}//catch
	}//main
}//TestFile03


