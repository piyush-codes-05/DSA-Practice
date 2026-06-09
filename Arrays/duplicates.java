import java.util.Scanner;
class duplicates{
    public static void main(String args[]){
        int arr[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
       for(int i=0;i<arr.length;i++){
        boolean isduplicate =false;
        for(int j=0;j<i;j++){
            if (arr[i]==arr[j]){
                isduplicate=true;
            }
        }
        if(!isduplicate){
            System.out.println(arr[i]);
        }
    }
}
}
  
