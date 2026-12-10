import java.util.*;
import java.io.*;

class Solution {
    static Queue<Character> colors;
    static Queue<Integer> oranges, blues;
    static int orange, blue;
	public static void main(String args[]) throws Exception	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());
        for(int tc=1; tc<=T; tc++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            colors = new LinkedList<>();
            oranges = new LinkedList<>();
            blues = new LinkedList<>();
            for(int i=0; i<N; i++){
                char color = st.nextToken().charAt(0);
                int index = Integer.parseInt(st.nextToken());
                colors.offer(color);
                if(color == 'O'){
                    oranges.offer(index);
                } else {
                    blues.offer(index);
                }
            }
            orange = 1;
            blue = 1;
            int time = 0;
            while(!colors.isEmpty()){
                time++;
                if(colors.peek() == 'O'){
                    if(orange == oranges.peek()){
                        colors.poll();
                        oranges.poll();
                    } else {
                        moveOrange();
                    }
                    moveBlue();
                } else {
                    if(blue == blues.peek()){
                        colors.poll();
                        blues.poll();
                    } else {
                        moveBlue();
                    }
                    moveOrange();
                }
            }
            int answer = time;
			sb.append("#").append(tc).append(" ").append(answer).append("\n");
		}
        bw.write(sb.toString());
        bw.flush();
	}
    public static void moveOrange(){
        if(oranges.isEmpty()){
            return;
        }
        if(orange < oranges.peek()){
            orange++;
        } else if(orange > oranges.peek()){
            orange--;
        }
    }
    public static void moveBlue(){
        if(blues.isEmpty()){
            return;
        }
        if(blue < blues.peek()){
            blue++;
        } else if(blue > blues.peek()){
            blue--;
        }
    }
}