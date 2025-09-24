package assignment1;

public class TetranacciDemo {

	public static void main(String[] args) {
		
		int n = 10;
		
		System.out.println(multiple_tetranacci(n));
		
		System.out.println(linear_tetranacci(n));
		
		System.out.println(tail_tetranacci(n, 0, 0, 0, 1));

	}

	private static int tail_tetranacci(int n, int i, int j, int k, int l) {
		
		if (n <= 3) {
			if (n==3) {
				return l;
			}
			return i;
		}
		
		return tail_tetranacci(n-1, j, k, l, l+k+j+i);
	}

	private static int linear_tetranacci(int n) {

		// base cases
		if (n<=3) {
			if (n==3) {
				return 1;
			}
			return 0;
		}
		
		int t0 = 0, t1 = 0, t2 = 0, t3 = 1, result = 0;
		
		for (int i = 4; i <=n; i++) {
			result = t0 + t1 +t2 + t3;
			//circulation
			t0=t1;
			t1=t2;
			t2=t3;
			t3=result;
		}
		
		return result;
	}

	private static int multiple_tetranacci(int n) {
		
		if (n<=3) {
			if (n==3) 
				return 1;
			return 0;
		}
		
		return (multiple_tetranacci(n-1)+multiple_tetranacci(n-2)+multiple_tetranacci(n-3)+multiple_tetranacci(n-4));
		
	}
	
	

}
