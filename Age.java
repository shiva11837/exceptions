package exceptions;

import java.util.Scanner;

class InvalidAgeException extends Exception{
	InvalidAgeException(String message){
		super(message);
	}
}
public class Age {
	public static void Validate(int age) throws InvalidAgeException{
		if(age<18) {
			throw new InvalidAgeException("not elgible");
		}
		System.out.println("eligible to vote"+age);
	}
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)){
			System.out.println("enter age");
			int age = sc.nextInt();
			Validate(age);
		}
		catch(Exception e) {
			System.out.println(""+e.getMessage());
		}
	}
}
