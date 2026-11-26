package ejercicio_examen2_psp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

	public static void main(String[] args) {
		
		Path dirFicheros = Path.of("./ficheros");
		if(!Files.exists(dirFicheros)) {
			try {
				Files.createDirectory(dirFicheros);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		for (int i = 1; i <= 100; i++) {
			try {
				ProcessBuilder pb = new ProcessBuilder("java", "./src/ejercicio_examen2_psp/CrearFichero.java", "fichero_"+i);
				Process process = pb.start();
				BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
				process.waitFor();
				String linea = br.readLine();
				if(linea != null) {
					System.out.println(linea);
				}
				
			} catch (IOException e) {
				e.printStackTrace();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		System.out.println("Se han creado 100 ficheros en la carpeta: " + dirFicheros.toFile());
		
		

	}

}
