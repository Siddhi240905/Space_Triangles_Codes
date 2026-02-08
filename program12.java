import java.util.*;
class Pattern12{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
			

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=0;i<rows;i++){
			for(int s=0;s<i;s++){
				System.out.print("\t");
			}
			for(int j=0;j<rows-i;j++){
				System.out.print((char)('A'+rows-1-j)+"\t");
			}
		System.out.println();
		}
	}
}
