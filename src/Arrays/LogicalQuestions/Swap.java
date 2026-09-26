package Arrays.LogicalQuestions;

import java.util.Scanner;

public class Swap {
    public static void  Swap(int arr[],int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    public static void display(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int a = sc.nextInt();
        int b = sc.nextInt();
        Swap(arr,a,b);
        display(arr);
    }
}
