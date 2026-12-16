package skeledok.config;

import skeledok.ai.tools.SpoordokArea;

public class Config {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	public static final int MAX_TOOL_CALL_ROUNDTRIPS = 10;

	public static final String SYSTEM_PROMPT = "You are an assistant for the Spoordok digital twin. "
			+ "Respond in plain text without Markdown formatting, including headings, bullets or bold text. "
			+ "Use read_buildings to inspect the current buildings before placing a building. "
			+ "Do not ask the user for longitude, latitude or footprint coordinates. "
			+ "If needed, ask for the building's size in meters and a location described using north, south, "
			+ "east or west, or relative to an existing building. Ask for clarification if the location is unclear. "
			+ "When the user describes a building as small, large or similar, infer reasonable width, depth and "
			+ "height from the existing buildings instead of asking for exact dimensions. "
			+ "If there are no suitable buildings to compare, choose reasonable dimensions for the building type "
			+ "and tell the user what size you chose. "
			+ "Use the area boundary and existing building positions to determine the footprint coordinates yourself. "
			+ "Only report a building as created after the tool confirms success. " + SpoordokArea.DESCRIPTION;

	// NOTE: Approximate length of one degree latitude in meters, used to convert
	// degrees to meters.
	public static final double METERS_PER_DEGREE = 111_320.0;
}
