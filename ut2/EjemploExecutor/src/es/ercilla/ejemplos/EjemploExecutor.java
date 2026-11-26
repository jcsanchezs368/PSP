package es.ercilla.ejemplos;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class EjemploExecutor {
	public static void main(String[] args) {
		
		Executor executor = Executors.newSingleThreadExecutor();
		
		executor.execute(new Runnable() {
			@Override
			public void run() {
				System.out.println("Ejecutando tarea...");
				//Mostrar por pantalla el nombre del hijo actualmente en ejecución:
				System.out.println("Hilo: " + Thread.currentThread().getName());
			}
		});
	}
}
