package Day1;




class Mobile{
	
		String brand;
		int price;
		String ram;
		
		void displayDetail() {
			System.out.println("The brand is:"+brand);
			System.out.println("Price:"+ price);
			System.out.println("RAM:"+ram);
		}
	
}



public class ClassandObject {
	
	public static void main(String[] args) {
		
		Mobile m=new Mobile();
		m.brand="Apple";
		m.price=60000;
		m.ram="6GB";
		m.displayDetail();
		
		Mobile m1=new Mobile();
		m1.brand="Samsung";
		m1.price=50000;
		m1.ram="8GB";
		m1.displayDetail();
		
		
		
		
		
		
		
	}

}
