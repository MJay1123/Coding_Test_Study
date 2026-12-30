import java.util.*;
import java.io.*;

public class Main {
	static Employee[] employees;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int N = Integer.parseInt(br.readLine());
		employees = new Employee[N];
		for(int i=0; i<N; i++) {
			employees[i] = new Employee(i, -1);
		}
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i=0; i<N; i++) {
			int parent = Integer.parseInt(st.nextToken());
			employees[i].parent = parent;
			if(parent != -1) {
				employees[parent].child.add(i);
			}
		}
		int answer = getTime(employees[0]);
		bw.write(answer + "\n");
		bw.flush();
	}
	public static int getTime(Employee e) {
		if(e.child.size() == 0) {
			return 0;
		}
		PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
		for(int i : e.child) {
			pq.offer(getTime(employees[i]));
		}
		int seq = 1;
		int max = 0;
		while(!pq.isEmpty()) {
			int time = pq.poll() + seq;
			seq++;
			max = Math.max(max, time);
		}
		return max;
	}
	static class Employee {
		int num;
		int parent;
		List<Integer> child;
		int time;
		public Employee(int num, int parent) {
			this.num = num;
			this.parent = parent;
			this.child = new ArrayList<>();
			this.time = 0;
		}
	}

}
