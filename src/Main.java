public class Main {

	public static void main(String[] args) {
		Car car = new Car("Suzuki");
		Truck truck = new Truck("MG Morris Garrage");
		car.startEngine();
		car.refuel();
		
		truck.startEngine();
		truck.refuel();
		
		destroyVehicle(car);
		destroyVehicle(truck);
	}
	
	public static void destroyVehicle(Vehicle vdes) {
		vdes.destroy();
	}
	
}
