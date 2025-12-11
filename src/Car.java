public class Car extends Vehicle implements Refuelable{

	public Car(String brand) {
		super(brand);
	}
	@Override
	public void refuel() {
		System.out.println(brand + " car refueled.");
	}
	@Override
	public void startEngine() {
		System.out.println(brand + " car started.");
	}
	
}

