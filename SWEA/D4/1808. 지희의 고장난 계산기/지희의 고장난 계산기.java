import java.util.*;
import java.io.*;

class Solution {
    static int[] keypads = new int[10];
    static int X;
    static int[] dp;
	public static void main(String args[]) throws Exception	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());
        for(int tc=1; tc<=T; tc++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int i=0; i<10; i++){
                keypads[i] = Integer.parseInt(st.nextToken());
            }
            X = Integer.parseInt(br.readLine());
            dp = new int[1000000 + 1];
            Queue<Integer> lQueue = new LinkedList<>();
            Queue<Integer> rQueue = new LinkedList<>();
            for(int i=0; i<10; i++){
                if(keypads[i] == 1){
                    dp[i] = 2;
                    lQueue.offer(1);
                    rQueue.offer(i);
                }
            }
            while(!lQueue.isEmpty()){
                int left = lQueue.poll();
                int right = rQueue.poll();
                for(int i=0; i<10; i++){
                    if(keypads[i] == 0){
                        continue;
                    }
                    int n1 = left * (right * 10 + i);
                    if(n1 <= X){
                        if(dp[n1] == 0 || dp[n1] >= dp[left * right] + 1){
                            dp[n1] = dp[left * right] + 1;
                            lQueue.offer(left);
                            rQueue.offer(right * 10 + i);
                        }
                    }
                    if(i == 1) {
                    	for(int j=0; j<10; j++) {
                    		if(keypads[j] == 0) {
                    			continue;
                    		}
                    		int n2 = left * right * (10 + j);
                    		if(n2 <= X) {
                    			if(dp[n2] == 0 || dp[n2] >= dp[left * right] + 3) {
                    				dp[n2] = dp[left * right] + 3;
                    				lQueue.offer(left * right);
                    				rQueue.offer(10 + j);
                    			}
                    		}
                    	}
                    } else {
	                    int n2 = (left * right) * i;
	                    if(n2 <= X){
	                        if(dp[n2] == 0 || dp[n2] >= dp[left * right] + 2){
	                            dp[n2] = dp[left * right] + 2;
	                            lQueue.offer(left * right);
	                            rQueue.offer(i);
	                        }
	                    }
                    }
                }
            }
            int answer = dp[X] == 0 ? -1 : dp[X];
            sb.append("#").append(tc).append(" ").append(answer).append("\n");
        }
        bw.write(sb.toString());
        bw.flush();
	}
}