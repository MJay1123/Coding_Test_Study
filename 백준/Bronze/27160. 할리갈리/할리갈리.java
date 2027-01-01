import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int N = Integer.parseInt(br.readLine());
		int[] arr = new int[4];
		for(int i=0; i<N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			String fruit = st.nextToken();
			int count = Integer.parseInt(st.nextToken());
			if(fruit.equals("STRAWBERRY")) {
				arr[0] += count;
			} else if(fruit.equals("BANANA")) {				
				arr[1] += count;
			} else if(fruit.equals("LIME")) {
				arr[2] += count;
			} else {
				arr[3] += count;
			}
		}
		boolean button = false;
		for(int i=0; i<4; i++) {
			if(arr[i] == 5) {
				button = true;
				break;
			}
		}
		if(button) {
			bw.write("YES\n");
		} else {
			bw.write("NO\n");
		}
		bw.flush();
	}

}
