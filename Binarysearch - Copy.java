import java.util.Scanner;
public class Binarysearch {
    static int binarysearch(int arr[],int low,int high,int key){
        if(low>high){
            return -1;
        }
        int mid = (low+high)/2;
        if(arr[mid] == key){
            return mid;
        }
        else if(key < arr[mid]){
            return binarysearch(arr,low,mid-1,key);
        }
        else{
            return binarysearch(arr,mid+1,high,key);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {10, 20, 30, 40, 50, 60};
        System.out.println("Enter element to search:");
        int key = sc.nextInt();
        int result = binarysearch(arr,0,arr.length-1,key);
        if(result == -1){
            System.out.println("Element not found");
        }
        System.out.println("Element found at the position " + result);
  
        }
}
