package edu.eci.arsw.samples;

import java.util.concurrent.CountDownLatch;

public class Main {

	public static void main(String[] args) {
		int numHilos=20;
		
		CountDownLatch latch = new CountDownLatch(numHilos);
		HiloProc[] hilos=new HiloProc[numHilos];
		
		for (int i=0;i<numHilos;i++){
			hilos[i]=new HiloProc(i, latch);
		}
		for (int i=0;i<numHilos;i++){
			hilos[i].start();
		}

		try {
			latch.await();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		long tiempoSuma=0;
		for (int i=0;i<numHilos;i++){
			tiempoSuma+=hilos[i].getResultado();
		}

		System.out.println("El tiempo promedio de la ejecucion fue de: " + (double)tiempoSuma/numHilos + " ms");
	}
	
}
