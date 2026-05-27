import java.util.Scanner;
public class Arraypractice {
     public void main(String[] args){
        int arr[] ;
        arr = new int[5];
        int n  =  arr.length;
        Scanner s = new Scanner(System.in);
  for(int i =0 ;i<5 ;i++){
         arr[i] = s.nextInt();
  }
         for(int i =0 ;i<5 ;i++){
             System.out.println(arr[i]);
         }

    }

}
