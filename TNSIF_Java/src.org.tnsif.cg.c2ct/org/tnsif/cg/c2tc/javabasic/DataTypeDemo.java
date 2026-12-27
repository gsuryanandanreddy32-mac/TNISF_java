package org.tnsif.cg.c2tc.javabasic;

public class DataTypeDemo {

	public static void main(String[] args) {
		int orderId=101;
		double price=299.99;
		boolean isDelivered=false;
		char rating='A';
		float Deliverydistance=5.3f;
		long deliveryBoyMobile=9876543210l;
		byte deliveryTime=45;
		short resturentID=12;
		
		//Non-primitive
		
		String CustomerName="Anajali";
		String[] foodItems= {"Burger ","fries","coke"};
		
		System.out.println("order Summery");
		System.out.println("Customer Name:" + CustomerName);
		System.out.println("orderId:" +orderId);
		System.out.println("resturentID;" +resturentID);
		System.out.println("is Delivered" +isDelivered);
		System.out.println("Delivery Boy Contact :"+deliveryBoyMobile);
	    System.out.println("Food items :");
	    for(String item:foodItems)
	    {
	    	System.out.println(" -" + item);
	    }
		System.out.println("Total price "+price);
		System.out.println("Delivery Distance "+Deliverydistance);
		System.out.println("Excpeted Time :"+deliveryTime);
		System.out.println("Is Delievered "+isDelivered);
		System.out.println("Rating "+rating);
		

		
	}

}
