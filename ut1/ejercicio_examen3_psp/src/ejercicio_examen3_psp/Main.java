package ejercicio_examen3_psp;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
	
	public static void main(String[] args) {
		
		long numero = 5;
		
		try{
			
			for(int i = 0; i < 20; i++) {
				ProcessBuilder pb = new ProcessBuilder("java", "./src/ejercicio_examen3_psp/Cuadrado.java", String.valueOf(numero));
				Process process = pb.start();
				
				BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
				
				process.waitFor();
				
				String linea = br.readLine();
				if(linea != null) {
					System.out.println("CUADRADO DE " + numero + " = " + linea);
					numero = Long.parseLong(linea);
				}
				
			}
			
			System.out.println("CUADRADO FINAL: " + numero);
			
			
			
			
		}catch (Exception e) {
			// TODO: handle exception
		}

	}

}
