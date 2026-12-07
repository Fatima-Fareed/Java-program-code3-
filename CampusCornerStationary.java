public class CampusCornerStationary{
public static void main(String []args){
	String customername = "FatimaFareed";
	double total1 = 700;
	double total2 = 240.0;
	double total3 = 150.0;
	double total4 = 240.0;
		double subtotal = total1+total2+total3+total4;
		double deliverycharges = 250.0;
		double servicefee = 39.9;
			double finalamount = subtotal+deliverycharges+servicefee;

		System.out.println("=======================================================");
		System.out.println("\t\tCampus Corner Staionary");
		System.out.println("=======================================================");
		System.out.println("Customer Name:    = " +customername);
		System.out.println("Purchase Date:    16-11-2026  03:30 PM");
		System.out.println("=======================================================");
		System.out.println("Items\t Qty    Unit Price\t Total");
		System.out.println("-------------------------------------------------------");
		System.out.println("Notebook\t 2    350.0\t 700.0");
		System.out.println("Blue pen\t 3    80.0\t 240.0");
		System.out.println("File Folder\t 1    150.0\t 150.0");
		System.out.println("Marker\t\t 2    120.0\t 240.0");
		System.out.println("-------------------------------------------------------");
		System.out.println("Subtotal = \t\t\tRs. " +subtotal);
		System.out.println("Delivery charges = \t\tRs. " +deliverycharges);
		System.out.println("Service fee = \t\t\tRs. " +servicefee);
		System.out.println("-------------------------------------------------------");
		System.out.println("Final Amount = \t\t\tRs. " +finalamount);
		System.out.println("=======================================================");
		System.out.println("Thank you for visiting campus corner stationary!");
		System.out.print("=======================================================");

       }



}