import java.awt.Point;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

class Day6Part1 {
	public static void main(String[] args) throws IOException {
		if (args.length != 1) {
			System.err.println("Provide exactly one input filename");
			return;
		}

		List<String> inputLines = Files.readAllLines(Path.of(args[0]));
		Map<Integer, Set<Integer>> linkMap = linkSet(inputLines);
		Map<Point, Integer> pointMap = createGrid(linkMap);
		double width = Math.sqrt(pointMap.size());
		// printLinkMap(linkMap);
		// printPointMap(pointMap);
		System.out.println("Middle: " + pointMap.get(new Point((int) width / 2, (int) width / 2)));
	}
	private static Map<Point, Integer> createGrid(Map<Integer, Set<Integer>> linkMap) {
		Map<Point, Integer> pointMap = new HashMap<>();
		Point start = new Point(0, 0);
		Point next = new Point(start.x + 1, start.y);
		Integer number = findFirstCorner(linkMap);
		double width = Math.sqrt(linkMap.size());

		pointMap.put(start, number);
		pointMap.put(next, linkMap.get(number).stream().findFirst().get());

		// Top edge
		while (true) {
			number = findTopEdge(linkMap, pointMap.get(start), pointMap.get(next));
			if (number == null) break;
			start = next;
			next = new Point(start.x + 1, start.y);
			pointMap.put(next, number);
		}
		// System.out.println("pointMap: " + pointMap.size());
		while (pointMap.size() < width * width) {
			start = new Point(0, start.y + 1);
			next = new Point(start.x + 1, start.y);
			while (start.x < width) {
				number = findNext(linkMap, pointMap, start);
				// System.out.println("pointMap: " + pointMap.size() + " start: " + start + " next: " + next + " number: " + number);
				if (number == null) break;
				// System.out.println("Adding: " + number + " at " + start);
				pointMap.put(start, number);
				start = next;
				next = new Point(start.x + 1, start.y);
			}
		}
		return pointMap;
	}
	private static Integer findNext(Map<Integer, Set<Integer>> linkMap, Map<Point, Integer> pointMap, Point current) {
		for (Integer base : linkMap.keySet()) {
			Set<Integer> links = linkMap.get(base);
			if (current.x == 0 && links.size() <= 3 && links.contains(pointMap.get(new Point(current.x, current.y - 1))) && base != pointMap.get(new Point(current.x + 1, current.y - 1))) {
				linkMap.remove(pointMap.get(new Point(current.x, current.y - 1)));
				return base;
			} else if (base != pointMap.get(new Point(current.x - 1, current.y - 1)) && links.contains(pointMap.get(new Point(current.x - 1, current.y))) && links.contains(pointMap.get(new Point(current.x, current.y - 1)))) {
				linkMap.remove(pointMap.get(new Point(current.x, current.y - 1)));
				return base;
			}
		}
		return null;
	}
	private static Integer findTopEdge(Map<Integer, Set<Integer>> linkMap, Integer left, Integer right) {
		//System.out.println("findTopEdge: " + left + " " + right);
		for (Integer base : linkMap.keySet()) {
			// if left is corner or an edge
			Set<Integer> links = linkMap.get(base);
			if (base == right && links.size() == 2) {
				return null;
			}
			if (base != left && links.size() <= 3 && links.contains(right)) {
				return base;
			}
		}
		return null;
	}
	private static Integer findFirstCorner(Map<Integer, Set<Integer>> linkMap) {
		for (Integer base : linkMap.keySet()) {
			if (linkMap.get(base).size() == 2) {
				return base;
			}
		}
		return null;
	}
	private static Map<Integer, Set<Integer>> linkSet(List<String> inputLines) {
		Integer base;
		List<Integer> links;
		Map<Integer, Set<Integer>> linkMap = new HashMap<>();
		for (String line : inputLines) {
			String[] parts = line.split("-");
			base = Integer.parseInt(parts[0].trim());
			links = Arrays.stream(parts[1].split(","))
					.map(String::trim)
					.map(Integer::parseInt)
					.collect(Collectors.toList());
			addLink(linkMap, base, links);
			for (Integer link : links) {
				addLink(linkMap, link, base);
			}
		}
		return linkMap;
	}
	private static void addLink(Map<Integer, Set<Integer>> linkMap, Integer base, List<Integer> links) {
		if (!linkMap.containsKey(base)) {
			linkMap.put(base, new HashSet<>());
		}
		Set<Integer> linkSet = linkMap.get(base);
		linkSet.addAll(links);
	}
	private static void addLink(Map<Integer, Set<Integer>> linkMap, Integer base, Integer link) {
		if (!linkMap.containsKey(base)) {
			linkMap.put(base, new HashSet<>());
		}
		Set<Integer> linkSet = linkMap.get(base);
		linkSet.add(link);
	}
	private static void printLinkMap(Map<Integer, Set<Integer>> linkMap) {
		for (Integer base : linkMap.keySet()) {
			System.out.print(base + "-");
			Set<Integer> links = linkMap.get(base);
			String linkString = links.stream()
					.map(String::valueOf)
					.collect(Collectors.joining(","));
			System.out.println(linkString);
		}
	}
	private static void printPointMap(Map<Point, Integer> pointMap) {
		double width = Math.sqrt(pointMap.size());
			for (int y = 0; y <= width; y++) {
				for (int x = 0; x <= width; x++) {
					Point p = new Point(x, y);
					if (pointMap.containsKey(p)) {
						System.out.print(pointMap.get(p) + " ");
					} else {
						System.out.print("  ");
					}
				}
				System.out.println();
			}
	}
}
/*
7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3
*/