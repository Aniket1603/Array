//1.	Two Sum, Three Sum, Four Sum.
//2.	Find Rotate array by k steps.
//3.	the missing number(1 to n.
//4.	Find a duplicate number.
//5.	Merge sorted arrays.
//6.	Move all zeros to the end.


import java.util.*;
public class Main
{
    public static void main(String args[])
    {     // First Method Used
        //int ar1[] = {2,7,11,5};
        //int target = 7;
        //twoSum(ar1 ,target);
        
        //Second Method Used
       // int ar[] = {1,2,3,4,5,6,7};
        //int k = 3;
       // rotate(ar , k);
       
       // Thired Method
      // int ar[] = {0,1,2,3,4,5,6,7,8,9,10,12,13,14};
       //MissingNumber(ar);
       
       
       // Fourth number
       //int ar[] = {1,2,3,4,5,6,4,8,9,};
       //duplicateEmelent(ar);
       
       // fifth method
       //int ar1[] = {1,3,5,7};
       //int ar2[] = {2,4,6,8,};
       //mergeArray(ar1,ar2);
       
       // Sixth method
      // int ar[] = {1,4,2,0,0,5,8,4,0,0,5,0};
      // moveZero(ar);
       
    }
    
  public static void twoSum( int ar[] , int target)
  
    {
        for(int i=0;i<ar.length;i++)
        {
            
            for(int j=i+1;j<ar.length;j++)
            {
                if(target==(ar[i]+ar[j]))
                {
                    System.out.println("First index " +i+" second Index "+j);
                }
            }
        }
    }
  public static void rotate(int ar[] , int k)
  
  {
      int n = ar.length;
      k = k%n;
      reverse1(ar ,0 ,n-1);
      reverse1(ar,0,k-1);
      reverse1(ar,k,n-1);
      System.out.println(Arrays.toString(ar));
  }
  public static void reverse1(int ar[] , int start , int end)
  {
      while(start < end){
          int temp=ar[start];
          ar[start] = ar[end];
          ar[end] = temp;
          start++;
          end--;
      }
  }
    
  public static void MissingNumber(int ar[])
  {
      int  n = ar.length;
         int originalSum = n*(n+1)/2;
      int sum =0;
      for(int i=0;i<ar.length;i++)
      { 
          sum += ar[i];
          
      }
   
      System.out.println(originalSum-sum);
  }
  
  public static void duplicateEmelent(int ar[])
  {
      HashSet<Integer> h = new HashSet<Integer>();
      for(int i=0;i<ar.length;i++)
      {
          if(h.add(ar[i])==false)
          {
              System.out.println(ar[i]);
          }
      }
  }
  
  public static void mergeArray(int ar1[] , int ar2[])
  {
      int n = ar1.length;
      int m= ar2.length;
      int ar3[]  = new int[n+m];
      
      int i=0,j=0,k=0;
      while(i<n && j<m)
      {
          if(ar1[i] < ar2[j])
          {
              ar3[k++] = ar1[i++];
          }else{
              ar3[k++] = ar2[j++];
          }
      }
      while(i<n)
      {
          ar3[k++] = ar1[i++];
      }
       while(j<m)
      {
          ar3[k++] = ar2[j++];
      }
      System.out.println(Arrays.toString(ar3));
  }
  
  public static void moveZero(int ar[])
  {
      int count =0;
      int n = ar.length;
      for(int i=0;i<ar.length;i++)
      {
          if(ar[i] !=0)
          {
              ar[count++] = ar[i];
          }
      }
      while(count < n)
      {
          ar[count++] = 0;
      }
      System.out.println(Arrays.toString(ar));
  }
    
}
