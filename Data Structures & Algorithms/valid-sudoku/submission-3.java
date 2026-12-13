class Solution {
    public boolean isValidSudoku(char[][] board) {
       
        int L = board[0].length;
        int[] rows = new int[L];
        int cols[] = new int[L];

        int[][] b = new int[L][L];
        for(int i=0;i<L;i++){
            for(int j=0;j<L;j++){
                if(board[i][j]!='.'){
                    b[i][j]=board[i][j]-'0';
                }
            }
        }

        for(int i=0;i<L;i+=3){
            for(int j=0;j<L;j+=3){

                for(int i1=i;i1<i+3;i1++){
                     if(rows[i1]!=1){
                   boolean tr=  tracerow(i1,b,L); //3 rows
                   if(tr==false){
                     return false;
                   }
                   rows[i1]=1;
                 }
                }
                for(int j1=j;j1<j+3;j1++){
                    if(cols[j1]!=1){
                    boolean tc = tracecol(j1,b,L);// 3 cols
                    if(tc==false){
                        return false;
                    }
                    cols[j1]=1;
                }
                }
                
                boolean tracem = tracecube(i,j,b);// 3x3 matrix
                if(tracem==false){
                    return false;
                }
               

            }
        }

        return true;
    }
    boolean tracerow(int i, int[][] board,int L){

        
             Set<Integer> s = new HashSet<>();
            for(int j=0;j<L;j++){
                if(board[i][j]!=0 && !s.add(board[i][j])){
                return false;
                }
             }
        
       
        return true;
    }
     boolean tracecol(int j, int[][] board, int L){
       
             Set<Integer> s = new HashSet<>();
            for(int i=0;i<L;i++){
            if(board[i][j]!=0 && !s.add(board[i][j])){
                return false;
            }
            }
        
       
        return true;
    }
    boolean tracecube(int i, int j , int[][] board){
         Set<Integer> s = new HashSet<>();

        for(int i1=i;i1<i+3;i1++){
            for(int j1=j;j1<j+3;j1++){
                if(board[i1][j1]!=0 && !s.add(board[i1][j1])){
                    return false;
                }
            }
        }
        return true;
    }
}
