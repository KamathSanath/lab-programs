package Car;

public class Showroom {
	 public static void main(String[] args) {
	        Car c1 = new Car("Rolls Royce", "Boattail", 150, 28.5);
	        Car c2 = new Car("Maseratti", "YT900", 200, 46.0);
	        Car c3 = new Car("Tata", "Nano", 20, 80.0);

	        c1.displayDetails();
	        c2.displayDetails();
	        c3.displayDetails();

	        c1.setownerName("Ullas");  
	        c1.updatePrice(1600000);

	        System.out.println("After Updates:");
	        c1.displayDetails();

	        Car.showShowroomName();
	        Car.showTotalcar();
	    }
}
