
public class EmirpNumber {
	public boolean isprime(int num) {
		if(num<=1) return false;
		
		for(int i=2;i*i<=num;i++ ) {
			if(num%i==0) {
				return false;
			}
		}
		return false;
	}
	public int reverse(int num) {
		int rev = 0;
		while(num>0) {
			rev=rev*10+(num%10);
			num/=10;
		}
		return rev;
	}
	public boolean isEmirp(int num) {
		int rev = reverse(num);
		
		if(num==rev)
	}

	public static void main(String[] args) {
		

	}

}
