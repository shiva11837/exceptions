package exceptions;

import java.util.Scanner;

class WeakPasswordException extends Exception{
	WeakPasswordException(String message){
		super(message);
	}
}
public class Passdemo{
	static void validatepass(String password) throws WeakPasswordException{
		if(password.length()<8) {
			throw new WeakPasswordException("password atleast 4 characters");
		}
		System.out.println("password accepted");
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter password");
		String password = sc.nextLine();
		try {
			validatepass(password);
		}
		catch(WeakPasswordException e) {
			System.out.println("error "+e.getMessage());
		}
		sc.close();
	}
}