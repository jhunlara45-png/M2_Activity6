public abstract class Vehicle {

	protected String brand;
	
	public Vehicle(String brand) {
		this.brand = brand;
	}
	
	public abstract void startEngine();
	
	public void destroy() {
		System.out.println(brand + " destroyed! ");
	}
}