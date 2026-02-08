import java.util.*;
class Pattern14{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=0;i<rows;i++){
			for(int s=0;s<i;s++){
				System.out.print("\t");
			}
			if(rows%2==0){
				for(int j=i;j<rows;j++){
					if(j%2==0){
						System.out.print((65+j)+"\t");
					}else{
						System.out.print((char)(65+j)+"\t");
					}
				}
			}else{
				for(int j=i;j<rows;j++){
					if(j%2!=0){
						System.out.print((65+j)+"\t");
					}else{
						System.out.print((char)(65+j)+"\t");
					}
				}
			}
			System.out.println();
		}
	}
}
