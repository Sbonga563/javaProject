import java.util.Scanner;
public class DryCleaning{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		String clientName;
		double pricePerKg ;
		double weight;
		double totalAmt;
		String product;
		
		System.out.println("Enter client Name:");
		clientName = input.nextLine();
		
		System.out.println("Please enter a service code: O/o Wash Only, D/d Wash & Dry, I/i wash,dry&Iron , (Z/z to exit)");
		char serviceCode = input.next().charAt(0);
		
		if(serviceCode =='O'||serviceCode=='o'){
			pricePerKg = 25; 
		}else if(serviceCode =='D'||serviceCode=='d'){
			pricePerKg = 35;
		}else if(serviceCode =='I'||serviceCode=='i'){
			pricePerKg = 50;
		}else if(serviceCode =='Z'||serviceCode=='z'){
			System.out.println("End program");
			return;
		}else{
			System.out.println("Invalid service code");
			return;
		}
		
		System.out.println("Please enter a weight");
		weight = input.nextDouble();
		
		totalAmt = weight*pricePerKg;
		
		System.out.println("Client name "+ clientName);
		System.out.println("Service code "+ serviceCode);
		System.out.println("Weight "+weight+"kg");
		System.out.println("Total amount:R "+totalAmt);
		
	}
}