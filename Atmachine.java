import java.util.*;
public class Atmachine {
static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		Atm op = new Atmoperations();
		int atmNum=12345;
		int atmPin=123;
         System.out.println("Welcome to the ATM !!!");
         System.out.print("Enter the ATM number: ");
         int number=sc.nextInt();
         System.out.print("Enter the ATM pin: ");
         int pin=sc.nextInt();
         if(atmNum==number && atmPin==pin) {
        	 System.out.println("Validation successfull....");
        	 while(true) {
        		 System.out.println("1.check available balance\n2.withdraw amount\n3.deposit ammount\n4.view mini statement\n5.exit");
        		 System.out.print("Enter the choice: ");
        		 int choice=sc.nextInt();
        		 switch(choice) {
        		 	case 1: 
        		 		op.available_balance();
        		 		break;
    		 		case 2:
    		 			System.out.print("Enter the withdrawnAmount: ");
    		 			double withdrawAmount=sc.nextDouble();
    		 			op.withdraw(withdrawAmount);
    		 			break;
    		 		case 3:
    		 			System.out.print("Enter the depositAmount");
    		 			double depositAmount=sc.nextDouble();
    		 			op.deposit(depositAmount);
    		 			break;
    		 		case 4:
    		 			op.ministatement();
    		 			break;
    		 		case 5:
    		 			 System.out.println("Thank you for choosing ATM !!!");
    		 			return;
    		 		default:
    		 		System.out.println(	"Enter the valid choice");
	 			}
        		 
        	 }
        	
         }
         else {
        	 System.out.println("Incorrect Atm number or Pin number");
         }

	}

}

