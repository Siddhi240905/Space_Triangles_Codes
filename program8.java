import java.util.*;
class Pattern8{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=1;i<=rows;i++){
			int val = rows+1-i;
			for(int j=1;j<=i-1;j++){
				System.out.print("\t");
			}
			for(int k=1;k<=rows+1-i;k++){
				System.out.print(val+"\t");
			}
		System.out.println();
		}
	}
}
