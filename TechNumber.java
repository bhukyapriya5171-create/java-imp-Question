
public class TechNumber {
	public  boolean isTechNumber(int num) {
		int temp=num;
		int count=0;
		while(temp>0) {
			count++;
			temp/=10;
		}
	
	if(count% 2!=0) {
		return false;
	}
	int divisor=1;
	for(int i=1; i<=count/2; i++) {
		divisor*=10;
	}
	
	int firstHalf =num/divisor;
	int  secondHalf = num% divisor;
	int sum =firstHalf + secondHalf;
	
	return(sum * sum ==num);
	}

	public static void main(String[] args) {
		TechNumber obj = new TechNumber();
		
		System.out.println(obj.isTechNumber(2025));


	}

}
