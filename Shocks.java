import java.util.Scanner;

public class Shocks {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number of shocks:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int count=0;
        for (int j=0;j<n;j++){
           if(arr[j]!=-1){
            for (int k=j+1;k<n;k++){
                if (arr[j]==arr[k]){
                    count+=1;
                
                arr[j]=-1;
                arr[k]=-1;
                break;
            }
        }
    }
        }
        System.out.println("Number of duplicate shocks: " + count);
    }
    
}
