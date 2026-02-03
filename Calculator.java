public class Calculator{
	public static void main(String [] args){
		int fEx = square(add(multiply(3,4),multiply(5,7)));
		int sEx = add(square(add(4,7)),square(add(8,3)));
		
		System.out.println("First expression - " + fEx);
		System.out.println("Second expression - " + sEx);
	}
	public static int add(int a,int b){
		return a + b;
	}
	public static int multiply(int i,int j){
		return i*j;
	}
	public static int square(int n){
		return n*n;
	}
}