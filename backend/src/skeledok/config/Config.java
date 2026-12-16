package skeledok.config;

public class Config {
	public static final int MAX_TOOL_CALL_ROUNDTRIPS = 10;

	// NOTE: Approximate length of one degree latitude in meters, used to convert
	// degrees to meters.
	public static final double METERS_PER_DEGREE = 111_320.0;
}
