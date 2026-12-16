package skeledok.core;

import java.awt.geom.Area;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.util.List;

import skeledok.dtos.VertexRequest;

// NOTE: Keep this boundary in sync with the Spoordok polygon in frontend/src/main.js.
public final class SpoordokArea {
	///////////////////////////////////////////////////////////
	// Variables
	///////////////////////////////////////////////////////////
	public static final String DESCRIPTION = "The allowed Spoordok area is the polygon with longitude, latitude vertices "
			+ "(5.787759928698073, 53.197831145908), (5.789123554275904, 53.19763995957844), "
			+ "(5.788934967759822, 53.19602353198474), (5.776937964005922, 53.194528716741345), "
			+ "(5.774587885853288, 53.196901277127026), (5.774703939093954, 53.1976225789762), "
			+ "(5.786410809746187, 53.19704032421097), in that order. "
			+ "Use longitude and latitude in degrees; the entire building footprint must be inside this polygon.";

	private static final double[][] BOUNDARY = {
			{ 5.787759928698073, 53.197831145908 },
			{ 5.789123554275904, 53.19763995957844 },
			{ 5.788934967759822, 53.19602353198474 },
			{ 5.776937964005922, 53.194528716741345 },
			{ 5.774587885853288, 53.196901277127026 },
			{ 5.774703939093954, 53.1976225789762 },
			{ 5.786410809746187, 53.19704032421097 }
	};

	///////////////////////////////////////////////////////////
	// Methods
	///////////////////////////////////////////////////////////
	private SpoordokArea() {
	}

	public static boolean containsFootprint(List<VertexRequest> vertices) {
		if (vertices.size() < 3 || !hasValidCoordinates(vertices) || !hasValidEdges(vertices)) {
			return false;
		}

		Area footprint = createFootprint(vertices);
		if (footprint.isEmpty()) {
			return false;
		}

		// Any area left after subtraction lies outside the allowed boundary.
		footprint.subtract(createBoundary());
		return footprint.isEmpty();
	}

	///////////////////////////////////////////////////////////
	// Private methods
	///////////////////////////////////////////////////////////
	private static boolean hasValidCoordinates(List<VertexRequest> vertices) {
		for (VertexRequest vertex : vertices) {
			if (vertex.longitude() == null || vertex.latitude() == null || !Double.isFinite(vertex.longitude())
					|| !Double.isFinite(vertex.latitude())) {
				return false;
			}
		}

		return true;
	}

	private static boolean hasValidEdges(List<VertexRequest> vertices) {
		for (int i = 0; i < vertices.size(); i++) {
			VertexRequest start = vertices.get(i);
			VertexRequest end = vertices.get((i + 1) % vertices.size());
			if (start.longitude().equals(end.longitude()) && start.latitude().equals(end.latitude())) {
				return false;
			}

			for (int j = i + 1; j < vertices.size(); j++) {
				// Adjacent edges share a corner, so their intersection is expected.
				if (j == i + 1 || (i == 0 && j == vertices.size() - 1)) {
					continue;
				}

				VertexRequest otherStart = vertices.get(j);
				VertexRequest otherEnd = vertices.get((j + 1) % vertices.size());
				if (Line2D.linesIntersect(start.longitude(), start.latitude(), end.longitude(), end.latitude(),
						otherStart.longitude(), otherStart.latitude(), otherEnd.longitude(), otherEnd.latitude())) {
					return false;
				}
			}
		}

		return true;
	}

	private static Area createFootprint(List<VertexRequest> vertices) {
		Path2D.Double path = new Path2D.Double();
		VertexRequest first = vertices.get(0);
		path.moveTo(first.longitude(), first.latitude());

		for (int i = 1; i < vertices.size(); i++) {
			VertexRequest vertex = vertices.get(i);
			path.lineTo(vertex.longitude(), vertex.latitude());
		}

		path.closePath();
		return new Area(path);
	}

	private static Area createBoundary() {
		Path2D.Double path = new Path2D.Double();
		path.moveTo(BOUNDARY[0][0], BOUNDARY[0][1]);

		for (int i = 1; i < BOUNDARY.length; i++) {
			path.lineTo(BOUNDARY[i][0], BOUNDARY[i][1]);
		}

		path.closePath();
		return new Area(path);
	}
}
