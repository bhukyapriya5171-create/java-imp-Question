
public class AutomorphicNumber {
	public  boolean isAutomorphic(int num) {
		int square=num*num;
		int temp=num;
		while(temp>0) {
			if(temp%10!=square%10) {
				return false;
				
			}
			temp /= 10;
			square /=10;
			
		}
		return true;
	}

	public static void main(String[] args) {
		 AutomorphicNumber  obj =new  AutomorphicNumber();
		
		 if( obj.isAutomorphic(5)) {
			 System.out.println("is an Automorphic Number");
		 }
		 else {
			 System.out.println("Not is an Automorphic Number");
		 }

	}

}
