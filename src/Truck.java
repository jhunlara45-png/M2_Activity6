public class Truck extends Vehicle implements Refuelable{

	public Truck(String brand) {
		super(brand);
	}
	@Override
	public void refuel() {
		System.out.println(brand + "  refueled.");
	}
	@Override
	public void startEngine() {
		System.out.println(brand + " started.");
	}

}
