package ejercicio_examen_psp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

	public static void main(String[] args) {
		String a = "4";
		String b = "5";
		
		String c = "5";
		String d = "9";
		
		int suma1;
		int suma2;
		
		ProcessBuilder pb1 = new ProcessBuilder("java", "C:\\Users\\ciclos\\eclipse-workspace\\ejercicio_examen_psp\\src\\ejercicio_examen_psp\\Hijo1.java", a, b);
		ProcessBuilder pb2 = new ProcessBuilder("java", "C:\\Users\\ciclos\\eclipse-workspace\\ejercicio_examen_psp\\src\\ejercicio_examen_psp\\Hijo2.java", c, d);
		try {
			Process proceso1 = pb1.start();
			Process proceso2 = pb2.start();
			
			try(BufferedReader br = new BufferedReader(new InputStreamReader(proceso1.getInputStream()))){
				System.out.println("Resultado de Hijo1: ");
				proceso1.waitFor();
				suma1 = Integer.parseInt(br.readLine());
				System.out.println(suma1);
			}
			
			try(BufferedReader br2 = new BufferedReader(new InputStreamReader(proceso2.getInputStream()))){
				System.out.println("Resultado de Hijo2: ");
				proceso2.waitFor();
				suma2 = Integer.parseInt(br2.readLine());
				System.out.println(suma2);
			}
			
			System.out.println("Suma del resultado de Hijo1 e Hijo2: " + (suma1 + suma2));
			
			
			
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}
		
		
	}

}
