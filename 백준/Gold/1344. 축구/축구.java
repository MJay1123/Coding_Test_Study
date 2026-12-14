import java.util.*;
import java.io.*;

public class Main {
	static int[] primes = new int[] {2, 3, 5, 7, 11, 13, 17};
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int A = Integer.parseInt(br.readLine());
		int B = Integer.parseInt(br.readLine());
		double[] percentage = new double[2];
		for(int prime : primes) {
			percentage[0] += getPercentage(prime, A);
			percentage[1] += getPercentage(prime, B);
		}
		double answer = 1 - (1.0 - percentage[0]) * (1.0 - percentage[1]);
		bw.write(answer + "\n");
		bw.flush();
		getPercentage(9, 50);
	}
	public static int combination(int n, int r) {
		long up = 1;
		long down = 1;
		for(int i=0; i<r; i++) {
			up *= (n-i);
			down *= i+1;
		}
		int c = (int)(up / down);
		return c;
	}
	public static double getPercentage(int count, int percent) {
		double p = 1.0;
		for(int i=0; i<count; i++) {
			p *= percent;
			p /= 100;
		}
		for(int i=0; i<18-count; i++) {
			p *= (100 - percent);
			p /= 100;
		}
		p *= combination(18, count);
		return p;
	}
}
