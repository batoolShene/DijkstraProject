import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Comparator;

public class Dijkstra {
	private static String path;
	private static double distance;

	public double calculateDistance(City city1, City city2) { // using Haversine formula
		double x1 = city1.getLatitude();
		double y1 = city1.getLongitude();
		double x2 = city2.getLatitude();
		double y2 = city2.getLongitude();
		double dlat = x2 - x1; // difference in latitude
		double dlon = y2 - y1; // difference in longitude
		double a = Math.sin(dlat / 2) * Math.sin(dlat / 2)
				+ Math.cos(x1) * Math.cos(x2) * Math.sin(dlon / 2) * Math.sin(dlon / 2);
		double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
		final int R = 6371;
		return R * c;
	}

	public double[] dijkstra(int[][] graph, int sourceIndex, int targetIndex, City[] cities) {
		int n = graph.length; // number of cities
		double[] distances = new double[n]; // to store the shortest distance from the source to all cities
		int[] parent = new int[n]; // the parent city or the previous city in the path
		Arrays.fill(distances, Double.POSITIVE_INFINITY); // initialization
		Arrays.fill(parent, -1); // initialization
		distances[sourceIndex] = 0; // the distance from the source city to itself is zero

		PriorityQueue<Node> pq = new PriorityQueue<>(
				Comparator.comparingDouble(node -> node.getDistance())); /*
																			 * order the nodes by their distance
																			 */
		pq.add(new Node(sourceIndex, 0));

		while (!pq.isEmpty()) {
			Node currentNode = pq.poll(); // smallest distance node
			int currentCity = currentNode.getCity();
			double currentDistance = currentNode.getDistance();
			if (currentDistance > distances[currentCity]) {
				continue; // comparing , skip the distance if its greater
			}
			for (int i = 0; i < n; i++) {
				if (graph[currentCity][i] > 0) { // check if there is edge
					double distanceToNeighbor = currentDistance + graph[currentCity][i];
					if (distanceToNeighbor < distances[i]) { // if its shorter update it
						distances[i] = distanceToNeighbor;
						parent[i] = currentCity; // update the parent
						pq.add(new Node(i, distanceToNeighbor));
					}
				}
			}
		}

		// Print shortest path
		setPath(printShortestPath(parent, sourceIndex, targetIndex, cities));
		setDistance(distances[targetIndex]);

		return distances;
	}

	public String printShortestPath(int[] parent, int sourceIndex, int destinationIndex, City[] cities) {
		StringBuilder sb = new StringBuilder();
		int[] path = new int[parent.length];
		int currentIndex = 0;
		int current = destinationIndex;
		while (current != -1) {
			path[currentIndex++] = current;
			current = parent[current];
		}

		sb.append("Shortest path from ").append(cities[sourceIndex].getName()).append(" to ")
				.append(cities[destinationIndex].getName()).append(": ");
		for (int i = currentIndex - 1; i >= 0; i--) {
			sb.append(cities[path[i]].getName());
			if (i != 0) {
				sb.append(" -> ");
			}
		}
		sb.append("\n");
		return sb.toString();
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}
}
