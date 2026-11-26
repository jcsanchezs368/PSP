package es.ercilla.services;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class EjemploExecutorService {

	public static void main(String[] args) {
		// Pool de dos hilos
		ExecutorService executor = Executors.newFixedThreadPool(2);
		executor.submit(new Runnable() {
			@Override
			public void run() {
				System.out.println("Tarea 1 ejecutada por " + Thread.currentThread().getName());
			}
		});
		
		executor.submit(new Runnable() {
			@Override
			public void run() {
				System.out.println("Tarea 2 ejecutada por " + Thread.currentThread().getName());
			}
		});
		
		executor.shutdown();

	}

}
