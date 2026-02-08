import java.util.*;
class Pattern4{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=rows;i>=1;i--){
			for(int j=1;j<=i;j++){
				System.out.print("\t");
			}
			for(int k=i;k<=rows;k++){
				System.out.print((char)('A'+k-1)+"\t");
			}
		System.out.println();
		}
	}
}
