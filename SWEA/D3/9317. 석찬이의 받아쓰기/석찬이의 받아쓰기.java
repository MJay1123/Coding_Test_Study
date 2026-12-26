import java.util.*;
import java.io.*;

class Solution {
	public static void main(String args[]) throws Exception	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();
		int TC = Integer.parseInt(br.readLine());
		for(int tc=1; tc<=TC; tc++){
            int N = Integer.parseInt(br.readLine());
            String str1 = br.readLine();
            String str2 = br.readLine();
            int answer = 0;
            for(int i=0; i<N; i++){
                if(str1.charAt(i) == str2.charAt(i)){
                    answer++;
                }
            }
            sb.append("#").append(tc).append(" ").append(answer).append("\n");
		}
        bw.write(sb.toString());
        bw.flush();
	}
}