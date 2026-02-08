import java.util.*;
class Pattern7{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the numer of rows : ");
		int rows = sc.nextInt();

		for(int i=1;i<=rows;i++){
			for(int j=1;j<=i-1;j++){
				System.out.print("\t");
			}
			for(int k=1;k<=rows+1-i;k++){
				System.out.print("*\t");
			}
		System.out.println();
		System.out.println();
		}
	}
}
