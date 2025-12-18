
public class DuckNumber {
	public boolean isDuck(int num) {
		int temp =num;
		if(num==0) {
			return false;
			
		}
		while(temp>0) {
			int digit = temp%10;
			if(digit == 0) {
				return true;
			}
			temp /=10;
		}
		return false;
	}

	public static void main(String[] args) {
		DuckNumber obj = new DuckNumber();
		if(obj. isDuck(102)) {
			System.out.println("is a duck number");
		}
		else {
			System.out.println("is not a duck number");
		}
		
	}

}
