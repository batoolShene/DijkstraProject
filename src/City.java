public class City {
	private final String name;
	private final double longitude;
	private final double latitude;

	public City(String name, double latitude, double longitude) {
		this.name = name;
		this.latitude = latitude;
		this.longitude = longitude;
	}

	public String getName() {
		return name;
	}

	public double getLatitude() {
		return latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	double XWMin = 0, XWMax = 1050, YWMin = 0, YWMax = 824, XRMin = -180, XRMax = 180, YRMin = -90, YRMax = 90;

	public double calculateX() {
		double xw = (((longitude - XRMin) * (XWMax - XWMin)) / (XRMax - XRMin)) + XWMin;
		return xw;
	}

	public double calculateY() {
		double yw = YWMax + (((latitude - YRMin) * (YWMin - YWMax)) / (YRMax - YRMin));
		return yw;
	}

}