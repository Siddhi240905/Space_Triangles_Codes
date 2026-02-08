import java.util.*;
class Pattern13{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		if(rows%2==0){
			for(int i=0;i<rows;i++){
				for(int sp=0;sp<i;sp++){
					System.out.print("\t");
				}
				for(int j=0;j<=rows-i;j++){
					System.out.print((char)('A'+rows-1-j)+"\t");
				}
			System.out.println();
			}
		}
	}
}
					
