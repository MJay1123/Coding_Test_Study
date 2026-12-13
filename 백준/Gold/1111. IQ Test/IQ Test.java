import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int N = Integer.parseInt(br.readLine());
		int[] numbers = new int[N];
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i=0; i<N; i++) {
			numbers[i] = Integer.parseInt(st.nextToken());
		}
		if(N == 1) {
			bw.write("A\n");
		} else if(N == 2) {
			if(numbers[0] == numbers[1]) {
				bw.write(numbers[1] + "\n");
			} else {
				bw.write("A\n");
			}
		} else {
			int[] arr = new int[N-1];
			for(int i=0; i<N-1; i++) {
				arr[i] = numbers[i+1] - numbers[i];
			}
			if(arr[0] == 0) {
				boolean flag = true;
				for(int i=1; i<N-1; i++) {
					if(arr[i] != 0) {
						flag = false;
						break;
					}
				}
				if(flag) {
					bw.write(numbers[0] + "\n");
				} else {
					bw.write("B\n");
				}
			} else {
				double a = 1.0 * arr[1] / arr[0];
				if(a % 1 != 0) {
					bw.write("B\n");
				} else {
					int b = numbers[1] - (int)a * numbers[0];
					boolean flag = true;
					for(int i=0; i<N-1; i++) {
						if((int)a * numbers[i] + b != numbers[i+1]) {
							flag = false;
							break;
						}
					}
					if(flag) {
						int next = (int)a * numbers[N-1] + b;
						bw.write(next + "\n");
					} else {
						bw.write("B\n");
					}
				}				
			}
		}
		bw.flush();
	}
}