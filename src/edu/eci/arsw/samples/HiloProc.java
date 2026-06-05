package edu.eci.arsw.samples;

import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class HiloProc extends Thread{

	int waitPeriod=0;
	int idHilo=0;
	long resultado=0;
	private CountDownLatch latch;
	
	public HiloProc(int id, CountDownLatch latch){
		this.idHilo=id;
		this.latch=latch;
		Random rand = new Random(System.currentTimeMillis() + id);
		waitPeriod=Math.abs(rand.nextInt()%5000);
	}
	
	public void run(){
		int numit=10;
		long startTime=System.currentTimeMillis();
		try {
			for (int i=0;i<numit;i++){
				System.out.println("Soy el hilo "+idHilo+" y voy en el "+((float)((float)(i+1)/(float)numit)*100)+"% de mi tarea. P:"+waitPeriod);
				try {
					Thread.sleep(waitPeriod);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					throw new RuntimeException(e);
				}
			}
		} finally {
			resultado=System.currentTimeMillis()-startTime;
			latch.countDown();
		}
	}
	
	public long getResultado() {
		return resultado;
	}
}
