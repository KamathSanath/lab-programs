package Car;

public class Car {
	 String brand;
	 String model;
	 double price;
	 double mileage;
	 String ownerName;

	 static int totalcar;
	 static String ShowroomName="NMAMIT";

	 Car(String brand,String model,double price ,double mileage){
		 this.brand=brand;
		 this.model=model;
		 this.price=price;
		 this.mileage=mileage;
		 ownerName="Jatin";
		 totalcar++;
	 }
	 Car(String brand,String model,double price ,double mileage,String owner){
		 this.brand=brand;
		 this.model=model;
		 this.price=price;
		 this.mileage=mileage;
		 this.ownerName=owner;
		 totalcar++;
	 }
     public String getownerName(String owner) {
    	 return ownerName;
     }
     public void setownerName(String owner) {
    	 ownerName=owner;
     }
     public void displayDetails() {
    	 System.out.println("Brand:"+brand);
    	 System.out.println("Model:"+model);
    	 System.out.println("price:"+price);
    	 System.out.println("mileage:"+mileage);
    	 System.out.println("owner:"+ownerName);
     }
		public void updatePrice(double newPrice) {
			price=newPrice;
		}
		public static void showTotalcar() {
			System.out.println("Total Cars:"+totalcar);
		}
		public static void showShowroomName() {
			System.out.println("Showroom:"+ShowroomName);
		}
}


		 
		 