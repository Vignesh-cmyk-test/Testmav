package week6.day1;

public class Swappingnumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*		
		int a = 10;
		int b = 20;
		
		int tmep = a;  //temp =10
		a  = b;        //a= 20
		b = tmep;      // b= 10
		
		System.out.println("a value:"+a+ " b value: "+b);*/
		
		int a = 10;
		int b = 20;
		
		a= a+b;  // a = 30
		b = a-b; // b= 10
		a = a-b; // a = 20
		
		System.out.println("a value:"+a+ " b value: "+b);
	}

}
