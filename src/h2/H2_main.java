package h2;

public class H2_main {
	public static int[] cache = new int[1000];

	public static void main(String[] args) {
		

		int n = 24;
		benchmark(n);
		
	}
	public static void benchmark(int n) {


	    long start = System.nanoTime();
	    int result1 = fibonacci(n);
	    long end = System.nanoTime();
	    System.out.println("Fibonacci Ergebnis: " + result1);
	    System.out.println("Elapsed nanoseconds (fibonacci): " + (end - start));

	   
	    cache = new int[1000];


	    start = System.nanoTime();
	    int result2 = fibonacciCached(n);
	    end = System.nanoTime();
	   System.out.println("FibonacciCached Ergebnis: " + result2);
	    System.out.println("Elapsed nanoseconds (fibonacciCached): " + (end - start));


	    start = System.nanoTime();
	    int result3 = fibonacciI(n);
	    end = System.nanoTime();
	    System.out.println("FibonacciIterative Ergebnis: " + result3);
	    System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (end - start));
	}
		
		public static int fibonacci(int n) {
			if (n == 0) return 0;
		    if (n == 1) return 1;
		    return fibonacci(n - 1) + fibonacci(n - 2);
		

	


}
		
		 public static int fibonacciCached(int n) {
		        if (n == 0) return 0;
		        if (n == 1) return 1;

		        if (cache[n] != 0) {
		            return cache[n];
		        }

		        cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
		        return cache[n];
		    }

		
		public static int fibonacciI(int n) {
			if(n == 0) return 0;
			if(n == 1) return 1;
			int m = 1;
			int o = 0;
			for (int i = 1; i< n; i++) {
				m = m+o;
				o=m-o;
			}
			return m;
		}
}
