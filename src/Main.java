

class ps_2d_array {
    static void main() {
     int row = 4;
     int col = 4;
     int[][] arr = new int[row][col];
     for(int i=0; i<arr.length; i++){
         for(int j=0; j<arr.length; j++){
             arr[i][j] = 1;
         }
     }
//
        // create ps array
        int [][] ps = new int[row][col];
        ps[0][0] = arr[0][0];
        for(int i=0; i<arr.length; i++){
            ps[i][0] = arr[i][0];
        }
        for(int i=0; i<arr.length; i++){
            for(int j=1; j<arr.length; j++){
                ps[i][j]+=arr[i][j]+ps[i][j-1];
            }
        }
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                System.out.print(ps[i][j]+" ");
            }
            System.out.println();
        }
    }
}