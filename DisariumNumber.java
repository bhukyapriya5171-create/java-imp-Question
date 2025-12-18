
public class DisariumNumber {
	public int countDigits(int num) {
		int count =0;
		while(num>0) {
			count++;
			num/=10;
		}
		return count;
	}
	public int power(int base, int exp) {
		int result=1;
		for(int i=1;i<=exp;i++) {
			result*=base;
			
		}
		return result;
	}
	public boolean isDisarium(int num) {
		int count = countDigits(num);
		int temp =num;
		int sum=0;
		while(temp>0) {
			int digit = temp% 10;
			sum+=power(digit,count);
			count--;
			temp /=10;
		}
		return sum==num;
	}
	

	public static void main(String[] args) {
		DisariumNumber obj = new DisariumNumber();
		if(obj.isDisarium(135 )) {
			System.out.println("is a Disarium number");
		}
			
		
		
	else {
		System.out.println("not a Disarium number");
	}

	}
}
