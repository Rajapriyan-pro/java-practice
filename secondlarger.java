public class Secondlarger{
    public static void main(String[] args){
        int arr[]={10,34,2,97,100,17,171,1}
        for (int i=0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){}
            if (arr[i]<arr[j]){
                int temp =arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        System.out.println("the largest number is:"+arr[0]);
}