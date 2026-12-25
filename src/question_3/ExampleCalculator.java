package question_3;
import java.util.Scanner;

public class ExampleCalculator {

	public static void tests() {
		Calculator calc = new Calculator();
		
		System.out.println(">> mul");
		System.out.println(calc.mul(1,1));
		System.out.println(calc.mul(3,4));
		System.out.println(calc.mul(0,4));
		System.out.println(calc.mul(4,0));
		System.out.println(calc.mul(0,0));
		System.out.println(calc.mul(-2,3));
		System.out.println(calc.mul(2,-3));
		System.out.println(calc.mul(-2,-3));
		System.out.println("------------");
		
		System.out.println(">> div");
		System.out.println(calc.div(1,1));
		System.out.println(calc.div(8,4));
		System.out.println(calc.div(10,4));
		System.out.println(calc.div(2,10));
		System.out.println(calc.div(0,30));
		System.out.println(calc.div(0,0));
		System.out.println(calc.div(-8,4));
		System.out.println(calc.div(8,-4));
		System.out.println(calc.div(-8,-4));
		System.out.println("------------");
		
		System.out.println(">> mod");
		System.out.println(calc.mod(0,3));
		System.out.println(calc.mod(1,3));
		System.out.println(calc.mod(2,3));
		System.out.println(calc.mod(3,3));
		System.out.println(calc.mod(4,3));
		System.out.println(calc.mod(11,3));
		System.out.println(calc.mod(-2,3)); // -2
		System.out.println(calc.mod(4,-3)); // 1
		System.out.println(calc.mod(-2,-3)); // -2
		System.out.println("------------");
		
		System.out.println(">> fat");
		System.out.println(calc.fatorial(0));
		System.out.println(calc.fatorial(1));
		System.out.println(calc.fatorial(3));
		System.out.println(calc.fatorial(10));
		System.out.println(calc.fatorial(-6));
	}
	
	public static void main(String[] args) {
		//tests();
		
		int x, y;

		Scanner sc = new Scanner(System.in);
		System.out.println("Digite dois números inteiros: ");
		x = sc.nextInt();
		y = sc.nextInt();
		sc.close();
		
		Calculator calc = new Calculator();
		System.out.println("x * y = " + calc.mul(x,y));
		System.out.println("x / y = " + calc.div(x,y));
		System.out.println("x % y = " + calc.mod(x,y));
		System.out.println("x! = " + calc.fatorial(x));
		System.out.println("y! = " + calc.fatorial(y));
	}
	
}

