package ejercicio_examen2_psp;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CrearFichero {
	public static void main(String[] args) {
		String nombre;
		if(args.length != 0) {
			nombre = args[0];
			try(BufferedWriter bw = new BufferedWriter(new FileWriter("./ficheros/" + nombre + ".txt", false))){
				bw.write(nombre);
			} catch (IOException e) {
				e.printStackTrace();
			}
			System.out.println("FICHERO: " + nombre + " CREADO");
		}
		
	}
}
