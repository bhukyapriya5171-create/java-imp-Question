
public class FibonacciCheck {
	public boolean isperfectSquare(int num) {
		int i = 1;
		while(i*i>num){
			if(i*i==num) {
				return true;
			}
			i++;
		}
		return false;
	}
	public boolean isFibonacci(int n ) {
		int exp1= 5*n*n+4;
		int exp2= 5*n*n-4;
	
	return isperfectSquare(exp1)||isperfectSquare(exp2);
	}
	public static void main(String[] args) {
		 FibonacciCheck obj = new  FibonacciCheck();
	System.out.println(obj.isFibonacci(25)?"is fibonacci number":"not a fibonacci");

	}

}
