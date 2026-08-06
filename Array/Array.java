
//BINARYSEARCH

// public class Array{
//     public static int binarySearch(int arr[],int target){
//         int start=0;
//         int end=arr.length-1;
//         while (start<=end) {
//             int mid = (start+end)/2;
//             if(target==arr[mid] ){
//                 return mid ;
//             }else if(target<=arr[mid]){
//                 end=mid-1;
//             }else {
//                 start=mid+1;
//             }
            
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int arr[]={1,2,4,5,6,7,8,9,10};
//         int target = 10;
//         int index= binarySearch(arr,target);
//         System.out.println("target found at index:"+index);
        
//     }
// }



// PAIRS IN ARRAY 

// public class Array {
//     public static void Pairs(int arr[]){
//         for(int i=0; i<arr.length; i++){
//             for(int j=i+1;j<arr.length;j++){
//                 System.out.print("("+arr[i]+","+arr[j]+") ");
//             }
//             System.out.println();
//         }

//     }

//      public static void main(String[] args) {
//         int arr[]={2,4,6,8,10};
//         Pairs(arr);
        
//      }
// }



// //PRINT SUBARRAYS 
// public class Array {
//     public static void Pairs(int arr[]){
//         for(int i=0; i<arr.length; i++){
//             for(int j=i;j<arr.length;j++){
//                 for(int k=i; k<=j;k++){
//                     System.out.print(arr[k]+" ");

//                 }
//                 System.out.println();
              
               
//             }
//             System.out.println();
           
//         }

//     }

//      public static void main(String[] args) {
//         int arr[]={2,4,6,8,10};
//         Pairs(arr);
        
//      }
// }


//PRINT MAX SUBARRAYS SUM  PREFIX SUM 


// public class Array {
//     public static int maxSubArraySum(int arr[]){
//         
//         int max=Integer.MIN_VALUE;
//         prefix[0]=arr[0];
//         int currsum=0;
//         for(int i=1; i<arr.length; i++){
//             prefix[i]=prefix[i-1]+arr[i];
//         }
//         for(int i=0;i<prefix.length;i++){
//             for(int j=i;j<prefix.length;j++){
//                 currsum=i==0? prefix[j]: prefix[j]-prefix[i-1];
//               max=  Math.max(currsum,max);
//             }

            
//         }
//         return max;
//     }
//     public static void main(String[] args) {
        
//         int arr[]={2,-1,3,5,-6,7};
//         System.out.println(maxSubArraySum(arr));
//     }
// }


//PRINT MAX SUBARRAYS SUM  KADANES ALGORITHM

// 

//Trapped Rainwater 


// public class Array {
//     public static int trappedWater(int height[]){
//         int max=Integer.MIN_VALUE;
//         int left[]=new int[height.length];
//         int right[]=new int[height.length];
//         for(int i=0;i<height.length;i++){

//              if(i==0){
//                 left[i]=0;
//                 max=height[0];
//              }else {
//                 left[i]=max;

//              }
//              if(height[i]>max){
//                 max=height[i];
//             }
            
    
//         }
        
//         for(int i=height.length-1;i>=0;i--){
//             if(i==height.length-1){
//                 right[i]=0;
//                 max=height[height.length-1];
//              }else {
//                 right[i]=max;

//              }
//              if(height[i]>max){
//                 max=height[i];
//             }
//         }
//         int trapwater=0;
//         for(int i=0;i<height.length;i++){
//             trapwater += (Math.min(left[i], right[i]) - height[i] < 0)
//              ? 0
//              : (Math.min(left[i], right[i]) - height[i]);
//         }
//         return trapwater;
//     }

//     public static void main(String[] args) {
//         int arr[]={4,2,0,6,3,2,5};
//         System.out.println(trappedWater(arr));
//     }
// }




// public class Array {
//     public static int trappedWater(int height[]){
        
//         int leftmax=Integer.MIN_VALUE;
//         int rightmax=Integer.MIN_VALUE;
//         int count=height.length-1;
       
      
//         int trapwater=0;
//         for(int i=0;i<height.length;i++){
//            if(i==0){
//             leftmax=0;
//            }
//            if()
         
//         }
//         return trapwater;
//     }

//     public static void main(String[] args) {
//         int arr[]={4,2,0,6,3,2,5};
//         System.out.println(trappedWater(arr));
//     }
// }


//BEST TIME TO BUY AND SELL STOCK 


// public class Array {
//     public static int maxProfit(int arr[]){
//           int buyprice=arr[0];
//           int sellprice;
//           int maxprofit=Integer.MIN_VALUE;
//           for(int i=1;i<arr.length;i++){
//            sellprice=arr[i];
//            maxprofit=Math.max(maxprofit,(sellprice-buyprice));
//             buyprice=Math.min(arr[i], buyprice);
//           }
          

//           if(maxprofit>0){
//             return maxprofit;

//           }else{
//             return 0;
//           }
      
//     }

//      public static void main(String[] args) {
//         int arr[]={5,4,3,2,1};
//         System.out.println(maxProfit(arr));
//      }
// }



//Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.

// public class Array {
//     public static boolean isRepeats(int arr[]){
//         int count=0;
//         int ans;
//         for(int i=0;i<arr.length;i++){
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[i]==arr[j]){
//                     return true ;
//                 }
//             }
        
//         }
//         return false;
//     }

//      public static void main(String[] args) {
//         int arr[]={1,2,3,4,1,5};
//         System.out.println(isRepeats(arr));
//      }
// }


//BUBBLE Sort 

// import java.util.Arrays;

// public class Array {
//     public static void bubbleSort(int arr[]){
//         for(int i=0;i<arr.length-1;i++){
//             for(int j=0;j<arr.length-1-i;j++){
//                 if(arr[j]>arr[j+1]){
//                     int temp=arr[j+1];
//                     arr[j+1]=arr[j];
//                     arr[j]=temp;
//                 }
//             }
//         }
//         System.out.println(Arrays.toString(arr));

//     }

//      public static void main(String[] args) {
//         int arr[]={5,4,1,3,2};
//         bubbleSort(arr);
//      }
// }


//SELECTION SORT 

// import java.util.Arrays;

// public class Array {
//     public static void bubbleSort(int arr[]){
        
        
//         for(int i=0;i<arr.length-1;i++){
//              int  min=i;
//             for(int j=i+1;j<arr.length;j++){
            
//                 if(arr[j]<arr[min]){
//                     min=j;
//                 }
               
//                 }
//                 int temp=arr[i];
//                 arr[i]=arr[min];
//                 arr[min]=temp;
//             }
//               System.out.println(Arrays.toString(arr));
//         }
// public static int getMax(int[] arr,int start, int last){
//     int max = 0;
//     for(int i=start;i<=last;i++){
//         if(arr[i]>arr[max]){
//             max = i;
//         }
//     }
//     return max;
// }
// public static void selectionSort(int[] arr){
//     for(int i=0;i<arr.length-1;i++){
//         int last = arr.length-i-1;
//         int max = getMax(arr, 0, last);
        

//             int temp = arr[max];
//             arr[max]=arr[last];
//             arr[last]=temp;
//     }
//     System.out.println(Arrays.toString(arr));
// }
      
// public static void insertionSort(int[] arr){
//     for(int i=0;i<=arr.length-2;i++){
//         for(int j=i+1;j>0;j--){
//             if(arr[j-1]>arr[j]){
//                 int temp = arr[j];
//                 arr[j]=arr[j-1];
//                 arr[j-1]=temp;
//             }else{
//                 break;
//             }
//         }
//     }
//     System.out.println(Arrays.toString(arr));
// }

    

    //  public static void main(String[] args) {
    //     int arr[]={5,4,1,3,2};
    //     insertionSort(arr);
    //  }



// SELCTION SORT 

// import java.util.Arrays;

// public class Array {

//     public static void selctionSort(int arr[]){
//         for( int i=1 ; i<arr.length; i++){
//             int curr =arr[i];
//             int prev =i-1;
//             while(prev>=0 && arr[prev]>curr){
//                 arr[prev+1]=arr[prev];
//                 prev--;
//             }
//             arr[prev+1]=curr;
//         }
//         System.out.println(Arrays.toString(arr));
//     }

//     public static void main(String[] args) {
//         int arr[]={5,4,2,3,1};
//         selctionSort(arr);
        
//     }
// }



// import java.util.*;

// public class Array {
//     public static void bubbleSort(int arr[]){
        
        

//         for(int i=0; i<arr.length; i++){
//            int min =Integer.MAX_VALUE;
//             int pos=i;
//             for(int j=i+1; j<arr.length; j++){
                 
//                 if(arr[j]<min){
//                     min=arr[j];
//                     pos=j;
//                 }
//             }
//             if(arr[i]>arr[pos]){
//                 int temp=arr[i];
//                 arr[i]=arr[pos];
//                 arr[pos]=temp;

//             }
//         }
//         System.out.println(Arrays.toString(arr)

//         );
//     }

//     public static void main(String[] args) {
//         int arr []={5,4,3,2,1};
//         bubbleSort(arr);
//     }
// }

import java.util.Arrays;

public class Array {
    public static void selctionSort(int arr[]) {
        for(int i =0; i<arr.length-1;i++){
           int min=i;
            for(int j=i+1; j<arr.length ; j++){
               if(arr[j]<arr[min]){
                min=j;
               }
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int arr[]={5,4,3,2,1};
        selctionSort(arr);
    }
}