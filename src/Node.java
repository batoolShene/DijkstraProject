
public class Node {
	private int city; // Index of the city in the graph
	private double distance; // Distance of this city from the source city

	public Node(int city, double distance) {
		this.setCity(city);
		this.setDistance(distance);
	}

	public int getCity() {
		return city;
	}

	public void setCity(int city) {
		this.city = city;
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}
}