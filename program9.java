import java.util.*;
class Pattern9{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=rows;i>=1;i--){
			for(int j=1;j<=rows-i;j++){
				System.out.println("\t");
			}
			for(int k=1;k<=rows+1-i;k++){
				System.out.print(i+"\t");
			}
		System.out.println();
		}
	}
}
