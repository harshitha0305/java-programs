import.java.util.*;
class TwoD
{
	public static void main(string[] args)
	scanner s=new scanner(system.in);
	int rowls,col;
	 System.out.println("Enter row size:");
	rows=s.nextInt();
	System.out.println("Enter column size:");
	col=s.nextInt();
	int arr[][]=new int[rows][col];
	System.out.println("you've entered %d rows %d col",rows,col);
	 for(int i=0;i<arr.length;i++){
	 	for(int j=0;j<arr.length;j++){
			arr[i][j]=s.nextInt();
		}
	}
	 System.out.println("Enter row size:");
	rows=s.nextInt();
	System.out.println("Enter column size:");
	col=s.nextInt();
	int arr1[][]=new int[rows][col];
	 System.out.println("you've entered %d rows %d col",rows,col);
	 for(int i=0;i<arr.length;i++){
	 	for(int j=0;j<arr.length;j++){
			arr1[i][j]=s.nextInt();
		}
	}
	System.out.println("Array 1 elements are:");
	 for(int i=0;i<arr.length;i++){
	 	for(int j=0;j<arr.length;j++){
                   System.out.println(arr[i][j]+ " ");
	}
	System.out.println();
	}
	System.out.println("Array 2 elements are:");
	 for(int i=0;i<arr.length;i++){
	 	for(int j=0;j<arr.length;j++){
                   System.out.println(arr1[i][j]+ " ");
	}
	System.out.println();
	}
	(arr[0].length!=arr1.length){
	System.out.println(" matix multiplication not possible");
	}
	else
	{
	int[][]product=new int[arr.length][arr[0].length];
	 for(int i=0;i<arr.length;i++){
	 	for(int j=0;j<arr.length;j++){
			product[i][j]=0
	 for(int k=0;k<arr.length;k++){
	product[i][j]+=arr[i][j]*arr[k][j];
	System.out.println("product of array 1 and array 2 is:");
	for(int i=0;i<product.length;i++){
		for(int j=0;j<product.length;j++){
		System.out.println(product[i][j]+" ");
		}
		System.out.println();
	}
	close();
	
	
	
		
	
	
	

	