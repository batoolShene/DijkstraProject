import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Graph {
	City[] cities;
	int[][] adjacencyMatrix;
	Dijkstra algo = new Dijkstra();

	public void readFile() {
		try (Scanner scanner = new Scanner(new FileReader("C:\\Users\\batoo\\Desktop\\dijekstraFile.txt"))) {
			String line = scanner.nextLine();
			if (line == null) {
				throw new IOException("the file is empty");
			}

			String[] parts = line.split(" ");
			if (parts.length != 2) {
				throw new IOException("Invalid first line format.");
			}

			int citiesnumber = Integer.parseInt(parts[0]);
			int adjecentsnumber = Integer.parseInt(parts[1]);

			cities = new City[citiesnumber];
			adjacencyMatrix = new int[citiesnumber][citiesnumber];

			for (int i = 0; i < citiesnumber; i++) {
				line = scanner.nextLine();
				if (line == null) {
					throw new IOException("error while reading cities.");
				}
				parts = line.split(",");
				if (parts.length != 3) {
					System.err.println("incorrect city format: " + line);
					continue;
				}

				String name = parts[0].trim();
				double x = Double.parseDouble(parts[1].trim());
				double y = Double.parseDouble(parts[2].trim());

				cities[i] = new City(name, x, y);
			}
			int edgesRead = 0;
			while (scanner.hasNextLine() && edgesRead < adjecentsnumber) {
				line = scanner.nextLine();
				if (line == null) {
					throw new IOException("error while reading edges.");
				}
				parts = line.split(",");
				if (parts.length != 2) {
					System.err.println("Invalid edge format: " + line);
					continue;
				}
				String city1 = parts[0].trim();
				String city2 = parts[1].trim();
				int index1 = getIndex(city1);
				int index2 = getIndex(city2);
				if (index1 == -1 || index2 == -1) {
					System.err.println("Error: City not found in the list - '" + city1 + "' or '" + city2 + "'");
					continue;
				}

				double distance = algo.calculateDistance(cities[index1], cities[index2]);
				adjacencyMatrix[index1][index2] = (int) distance;
				adjacencyMatrix[index2][index1] = (int) distance;
				edgesRead++;
			}
			if (edgesRead < adjecentsnumber) {
				throw new IOException("incorrect number of edges in the file.");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public int getIndex(String cityName) {
		for (int i = 0; i < cities.length; i++) {
			if (cities[i].getName().equals(cityName)) {
				return i;
			}
		}
		return -1;
	}
}
