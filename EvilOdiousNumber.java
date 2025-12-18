
public class EvilOdiousNumber {
	public int countOnes(int num) {
		int count =0;
		while(num>0) {
			if(num % 2==1) {
				count++;
			}
			num/=2;
		}
		return count;
	}
	public boolean isEvil(int num) {
		return countOnes(num)%2==0;
		
	}

	public static void main(String[] args) {
		EvilOdiousNumber obj =new EvilOdiousNumber();
		if(obj.isEvil(5)) {
		System.out.println("is a Evil number");
		

	}
		else {
			System.out.println("is an odious number");
		}

}
}
