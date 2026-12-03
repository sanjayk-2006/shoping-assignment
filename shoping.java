
1. Shopping – Shopping Budget

A person has a shopping budget of Rs. 5,000. Keep adding product prices until the total shopping amount reaches or exceeds the budget.



import java.io.*;
import java.util.*;

class shoping{

	public static void main(String []args){
		
		int budget=5000;
		Scanner s=new Scanner(System.in);

		
		
		int total=0;
		int count=0;

		while(total<5000){
			System.out.println("Enter the product name");
			String name=s.nextLine();

			System.out.println("Enter the price name");
			int price=s.nextInt();
			s.nextLine();
	
			if(price<=0){
				System.out.println("Invalid Price");
			}
			else if(total+price<=budget){

				total=total+price;
				count++;

				System.out.println("Product Name :" + name);
				System.out.println("Product Price :" + price);
				System.out.println("Total Amount :" + total);

					if(total==budget){
						System.out.println("Amount Reached your Budget : 5000");
					}
					else{
						System.out.println("Available Balance :"+ (total-budget));
					}
			}
			else{
				System.out.println("Product Removed :"+ name);
				System.out.println("Budget Exceed");
				System.out.println("Available Balance :"+ (budget-total));
			}
		}
		

			System.out.println("\nShopping Completed");
        		System.out.println("Total Products Added: " + count);
        		System.out.println("Final Shopping Amount: " + total);
        		System.out.println("Remaining Budget: " + (budget - total));

        		s.close();

	}
}