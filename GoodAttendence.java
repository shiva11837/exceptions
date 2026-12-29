package exceptions;

import java.util.Scanner;

class LessAttendence extends Exception{
	LessAttendence(String message){
		super(message);
	}
}
public class GoodAttendence {
	static void PermitExam(int Attendence) throws LessAttendence{
		if(Attendence<75) {
			throw new LessAttendence("Attendence must be greater than 75");
		}
		System.out.println("permit to exam");
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter attendence");
		int Attendence = sc.nextInt();
		try {
			PermitExam(Attendence);
		}
		catch(LessAttendence e) {
			System.out.println("less "+ e.getMessage());
		}
		sc.close();
	}
}
