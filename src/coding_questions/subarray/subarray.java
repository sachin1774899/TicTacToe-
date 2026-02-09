package coding_questions.subarray;

import static coding_questions.subarray.subarray.PrrArray;

public class subarray {
    public static void main(String[] args) {
        int [] arr = new int[] {10,20,30};
//        PrrArray(arr, 0,2);
        SumOfSubarray(arr);

    }
    public static void PrrArray(int [] a, int s, int e){
        for(int i=s; i<=e; i++){
            System.out.println(a[i]);
        }
    }

    public static void SumOfSubarray(int[] a){

        for(int i=0; i<a.length; i++){
            for(int j=i; j<a.length; j++){
                int sum=0;
                for(int k=i; k<=j; k++){
                    sum += a[k];
                }
                System.out.println(sum);
            }
            System.out.println();
        }
    }
}
// 10 20 30