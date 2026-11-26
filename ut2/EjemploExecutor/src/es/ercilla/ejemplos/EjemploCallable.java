package es.ercilla.ejemplos;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class EjemploCallable {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor = Executors.newSingleThreadExecutor();
		
		Callable<Integer> tarea = new Callable<Integer>() {
			@Override
			public Integer call() throws Exception {
				System.out.println("Calculando suma en " + Thread.currentThread().getName());
				int suma = 0;
				for(int i = 1; i <= 10; i++) {
					suma += i;
					Thread.sleep(1000);
				}
				return suma;
			}
		};
		
		Future<Integer> resultado = executor.submit(tarea);
		
		System.out.println("Resultado de la suma: " + resultado.get());
		executor.shutdown();
	}
}
