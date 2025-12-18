
public class StrongNumber {
	public int Factioral(int n) {
		int fact =1;
		for(int i=1;i<=n;i++) {
			fact*=i;
		}
		return fact;
	}
	public boolean isStrong(int num) {
		int temp =num;
		int sum = 0;
		while(temp>0) {
			int digit =temp % 10;
			sum +=Factioral(digit);
			temp/=10;
		}
		return sum==num;
	}

	public static void main(String[] args) {
		StrongNumber obj = new StrongNumber();
		if(obj. isStrong(145)) {
		System.out.println("is a strong  number");
		 
	}else {
		System.out.println("is not a strong number");
	}

	}
}

