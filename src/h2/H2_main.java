package h2;

public class H2_main {
	public static void main(String[] args) {
		int n = 40;
		benchmark(n);
	}
	private static final long[] cache = new long[1000];
	
	public static void benchmark(int n) {
		long start, elapsed;
		
		start = System.nanoTime();
		long resultRekursiv = fibonacciRekursiv(n);
		elapsed = System.nanoTime() - start;
		System.out.printf("Elapsed nanoseconds (fibonacciRekursiv): %d%n " ,elapsed);
		System.out.printf("result(%d): %d%n%n ",n, resultRekursiv);
		
		start = System.nanoTime();
		long resultCached = fibonacciCached(n);
		elapsed = System.nanoTime() - start;
		System.out.printf("Elapsed nanoseconds (fibonacciCached): %d%n " ,elapsed);
		System.out.printf("result(%d): %d%n%n ",n, resultCached);
		
		start = System.nanoTime();
		long resultIterativ = fibonacciIterativ(n);
		elapsed = System.nanoTime() - start;
		System.out.printf("Elapsed nanoseconds (fibonacciIterativ): %d%n " ,elapsed);
		System.out.printf("result(%d): %d%n%n ",n, resultIterativ);
	}

	public static long fibonacciRekursiv(int n) {
		if (n <= 1) {
			return n;
		}
		return fibonacciRekursiv(n-1) + fibonacciRekursiv(n-2);
	}
	public static long fibonacciCached(int n) {
		if (n <= 1) {
			return n;
		}
		if (cache[n] != 0) return cache[n];
		cache[n] = fibonacciCached(n-1) + fibonacciCached(n-2);
		return cache[n];
	}
	
	public static long fibonacciIterativ(int n) {
		
		long n1 = 1, n2 = 2, n3 = 0;
		
	    for (int i = 3; i < n; i++) {
			System.out.println(n1 + " ");
			n3 = n2 + n1;
		    n1 = n2;
			n2 = n3;
		}
		return n3;
		}
}