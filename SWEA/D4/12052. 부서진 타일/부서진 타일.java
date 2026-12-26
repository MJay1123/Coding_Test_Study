import java.util.*;
import java.io.*;

class Solution {
    static int N, M;
    static char[][] tiles;
	public static void main(String args[]) throws Exception	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();
		int TC = Integer.parseInt(br.readLine());
        for(int tc=1; tc<=TC; tc++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            tiles = new char[N][M];
            for(int r=0; r<N; r++){
                String str = br.readLine();
                for(int c=0; c<M; c++){
                    tiles[r][c] = str.charAt(c);
                }
            }
            String answer = "YES";
            if(!checkTiles()){
                answer = "NO";
            }
            sb.append("#").append(tc).append(" ").append(answer).append("\n");
        }
        bw.write(sb.toString());
        bw.flush();
	}
    public static boolean checkTiles(){
        for(int r=0; r<N; r++){
            for(int c=0; c<M; c++){
                if(tiles[r][c] == '#'){
                    changeTiles(r, c);
                }
            }
        }
        for(int r=0; r<N; r++){
            for(int c=0; c<M; c++){
                if(tiles[r][c] == '#'){
                    return false;
                }
            }
        }
        return true;
    }
    static int[][] around = {{0, 0}, {0, 1}, {1, 0}, {1, 1}};
    public static void changeTiles(int r, int c){
        boolean flag = true;
        for(int i=0; i<4; i++){
            int nr = r + around[i][0];
            int nc = c + around[i][1];
            if(checkRange(nr, nc) && tiles[nr][nc] == '#'){
                continue;
            } else {
            	flag = false;
            }
        }
        if(flag){
            for(int i=0; i<4; i++){
                int nr = r + around[i][0];
                int nc = c + around[i][1];
                tiles[nr][nc] = '.';
            }   
        }
    }
    public static boolean checkRange(int r, int c){
        return r >= 0 && r < N && c >= 0 && c < M;
    }
}