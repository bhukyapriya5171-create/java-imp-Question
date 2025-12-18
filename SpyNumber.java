
public class SpyNumber {
	public  void isSpyNum(int num) {
		 
		 int temp=num;
		
		 int sum=0;
		 int product = 1;
		 while(temp>0) {
			 int digit=temp%10;
			 sum+=digit;
			 product*=digit;
			 temp/=10;
		 }
		 if(sum==product) {
		 System.out.println(num + "is a spy number");
		 

	}else {
		
		System.out.println(num+ "is not a spy number");
	}
}



	public static void main(String[] args) {
		SpyNumber obj =new SpyNumber(); 
		obj.isSpyNum(123);
	}
	}


