package org.tnsif.cg.c2tc.stringdemo;

public class StringBufferDemo {

	public static void main(String[] args) {
		
		StringBuffer sb = new StringBuffer("start\n"); 
		
//		create the first thread
		
		Thread thread1 = new Thread(()->{
			sb.append("Message from thread1\n");
		});
		
		Thread thread2 = new Thread(()->{
			sb.append("Message from thread2\n");
		});
		
		thread1.start();
		thread2.start();
		
		try {
			thread1.join();//wait here until the thread 1 is complete
			thread2.join();//wait here until the thread 2 is complete
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
		
		System.out.println("Final String Buffer\n"+sb.toString());

	}

}
