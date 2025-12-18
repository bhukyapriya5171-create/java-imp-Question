public class Buzznumber {
	public boolean isBuzz(int num) {
		return (num%10==7)||(num%7==0);
		
	}

	public static void main(String[] args) {
		 Buzznumber obj =new  Buzznumber();
		 if(obj.isBuzz(21)) {
			 System.out.println(" is buzz nummber");
		 }
		 else {
			 System.out.println("is not buzz number");
		 }
		
		
	}

}
