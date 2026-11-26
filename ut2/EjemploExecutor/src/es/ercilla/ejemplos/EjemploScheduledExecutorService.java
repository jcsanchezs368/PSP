package es.ercilla.ejemplos;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class EjemploScheduledExecutorService {

	public static void main(String[] args) {
		ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
		
		System.out.println("Programa iniciado");
		
		executor.schedule(new Runnable() {
			@Override
			public void run() {
				System.out.println("Tarea ejecutada después de 5 segundos");
				System.out.println("Hilo: " + Thread.currentThread().getName());
			}
		}, 5, TimeUnit.SECONDS);
		System.out.println("La tarea ha sido programada");
		
		executor.shutdown();
		
	}
	

}
