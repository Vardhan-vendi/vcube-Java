package com.jvm;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class GarbageDemo {
	static int count= 0;
	
	
	void hello() {
		GarbageDemo g1 = new GarbageDemo();
		
		System.out.println("hello...............");
	}
	
	
	@Override
	protected void finalize() throws Throwable {
		
		count ++;
		System.out.println("gc called--->");
		System.out.println(Thread.currentThread());
	}
	
	public static void main(String[] args) {
		
		System.out.println("main Started .............");
		GarbageDemo g1 = new GarbageDemo();
		GarbageDemo g2 = new GarbageDemo();
		GarbageDemo g3 = new GarbageDemo();
		
		System.out.println(Thread.currentThread());
		 System.out.println("Active Threads: " + Thread.activeCount());
		 
		 System.out.println("*****************************************************");
		
		g1 = null;
		g3 = g2;
		
		new GarbageDemo().hello();
		System.gc();
		System.out.println("Active Threads: " + Thread.activeCount());
		System.out.println(Thread.currentThread());
	
		
//		To see
//		ThreadMXBean bean =
//		    ManagementFactory.getThreadMXBean();
//
//		System.out.println("JVM Thread Count: " + bean.getThreadCount());
//
//		for (Thread t : Thread.getAllStackTraces().keySet()) {
//		    System.out.println(t.getName() + " : " + t.getState());
//		}
		
		System.out.println("main end .............");

	}

}
