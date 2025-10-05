import java.util.*;
public class CheckOddOrEven{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	    System.out.print("Enter The Number: ");
		int num = sc.nextInt();
		if(num %2==0){
			System.out.println("The Number '" +num+ "' is even");
		}
		else{
			System.out.println("The number " +num+ " is odd");
		}
		System.out.println("bye!");
	}
}