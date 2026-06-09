import java.util.*;
public class OdevRan{
	public static int oddEven(int num){
		
		String name ="Shambo";
		if(num%2==0){
			System.out.println("it is even number");
			System.out.println();
			for(int i=1;i<=num;i++){
				while(true){
					System.out.println(name);
					break;
				}
			}
		}
		else if(num%2!=0){
			System.out.println("it is odd number");
			System.out.println();
			for(int i=1;i<=num;i++){
			while(true){
			System.out.println("govinda");
			break;
			}
		}
	}else{
		System.out.println("invalid number");
	}
	
	return 0;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your num value:");
		int num = sc.nextInt();
		System.out.print(oddEven(num));
	}
}
			

			