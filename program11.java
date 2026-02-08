import java.util.*;
class Pattern11{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=1;i<=rows;i++){
			for(int s=1;s<=i-1;s++){
				System.out.print("\t");
			}
			for(int j=i;j<=rows;j++){
				System.out.print(j+"\t");
			}
		System.out.println();
		}
	}
}
