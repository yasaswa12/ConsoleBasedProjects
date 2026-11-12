package com.tcs;
import java.util.*;
public class MaxMathBox {

    static class Point {
        double x, y;

        Point(double x, double y) {
            this.x = Math.round(x * 100.0) / 100.0;
            this.y = Math.round(y * 100.0) / 100.0;
        }
    }

    static class Stick {
        Point a, b;

        Stick(Point a, Point b) {
            this.a = a;
            this.b = b;
        }
    }

    static class Edge {
        int to, id;

        Edge(int to, int id) {
            this.to = to;
            this.id = id;
        }
    }

    static ArrayList<Edge>[] graph;
    static boolean[] visited;
    static int[] parent, depth;
    static ArrayList<Integer> cycle;

    static double cross(double ax, double ay,
                        double bx, double by) {
        return ax * by - ay * bx;
    }

    static double distance(Point a, Point b) {
        return Math.hypot(a.x - b.x, a.y - b.y);
    }

    static String key(Point p) {
        return String.format(Locale.US,
                "%.2f,%.2f", p.x, p.y);
    }

    // Find intersection between two line segments
    static Point intersection(Stick s1, Stick s2) {

        double ax = s1.a.x, ay = s1.a.y;
        double bx = s1.b.x, by = s1.b.y;

        double cx = s2.a.x, cy = s2.a.y;
        double dx = s2.b.x, dy = s2.b.y;

        double rx = bx - ax;
        double ry = by - ay;

        double sx = dx - cx;
        double sy = dy - cy;

        double den = cross(rx, ry, sx, sy);

        if (Math.abs(den) < 1e-9)
            return null;

        double t = cross(cx - ax, cy - ay,
                         sx, sy) / den;

        double u = cross(cx - ax, cy - ay,
                         rx, ry) / den;

        if (t < -1e-9 || t > 1 + 1e-9 ||
            u < -1e-9 || u > 1 + 1e-9)
            return null;

        return new Point(ax + t * rx,
                         ay + t * ry);
    }

    static boolean dfs(int u, int parentEdge) {

        visited[u] = true;

        for (Edge e : graph[u]) {

            int v = e.to;

            if (e.id == parentEdge)
                continue;

            if (!visited[v]) {

                parent[v] = u;
                depth[v] = depth[u] + 1;

                if (dfs(v, e.id))
                    return true;

            } else if (depth[v] < depth[u]) {

                cycle = new ArrayList<>();

                int cur = u;
                cycle.add(cur);

                while (cur != v) {
                    cur = parent[cur];
                    cycle.add(cur);
                }

                return true;
            }
        }

        return false;
    }

    static double polygonArea(ArrayList<Integer> c,
                              ArrayList<Point> points) {

        double area = 0;
        int n = c.size();

        for (int i = 0; i < n; i++) {

            Point p = points.get(c.get(i));
            Point q = points.get(c.get((i + 1) % n));

            area += p.x * q.y - q.x * p.y;
        }

        return Math.abs(area) / 2.0;
    }

    static double polygonPerimeter(ArrayList<Integer> c,
                                   ArrayList<Point> points) {

        double perimeter = 0;
        int n = c.size();

        for (int i = 0; i < n; i++) {

            Point p = points.get(c.get(i));
            Point q = points.get(c.get((i + 1) % n));

            perimeter += distance(p, q);
        }

        return perimeter;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Stick[] sticks = new Stick[n];

        double totalLength = 0;

        for (int i = 0; i < n; i++) {

            Point a = new Point(sc.nextDouble(),
                                sc.nextDouble());

            Point b = new Point(sc.nextDouble(),
                                sc.nextDouble());

            sticks[i] = new Stick(a, b);

            totalLength += distance(a, b);
        }

        // Store all endpoints and intersection points
        ArrayList<Point>[] cuts = new ArrayList[n];

        for (int i = 0; i < n; i++) {

            cuts[i] = new ArrayList<>();

            cuts[i].add(sticks[i].a);
            cuts[i].add(sticks[i].b);
        }

        // Calculate intersections
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                Point p = intersection(sticks[i],
                                       sticks[j]);

                if (p != null) {
                    cuts[i].add(p);
                    cuts[j].add(p);
                }
            }
        }

        ArrayList<Point> points = new ArrayList<>();

        HashMap<String, Integer> map = new HashMap<>();

        // Assign unique IDs to points
        for (int i = 0; i < n; i++) {

            for (Point p : cuts[i]) {

                String k = key(p);

                if (!map.containsKey(k)) {

                    map.put(k, points.size());
                    points.add(p);
                }
            }
        }

        int v = points.size();

        graph = new ArrayList[v];

        for (int i = 0; i < v; i++)
            graph[i] = new ArrayList<>();

        int edgeId = 0;

        HashSet<String> usedEdges = new HashSet<>();

        // Split every stick at its intersection points
        for (int i = 0; i < n; i++) {

            final Stick s = sticks[i];

            cuts[i].sort((p, q) -> {

                double t1 = (p.x - s.a.x) *
                            (s.b.x - s.a.x) +
                            (p.y - s.a.y) *
                            (s.b.y - s.a.y);

                double t2 = (q.x - s.a.x) *
                            (s.b.x - s.a.x) +
                            (q.y - s.a.y) *
                            (s.b.y - s.a.y);

                return Double.compare(t1, t2);
            });

            ArrayList<Point> unique = new ArrayList<>();

            for (Point p : cuts[i]) {

                if (unique.isEmpty() ||
                    !key(unique.get(unique.size() - 1))
                        .equals(key(p))) {

                    unique.add(p);
                }
            }

            for (int j = 0; j + 1 < unique.size(); j++) {

                int a = map.get(key(unique.get(j)));
                int b = map.get(key(unique.get(j + 1)));

                int x = Math.min(a, b);
                int y = Math.max(a, b);

                String ek = x + "-" + y;

                if (!usedEdges.contains(ek)) {

                    usedEdges.add(ek);

                    graph[a].add(new Edge(b, edgeId));
                    graph[b].add(new Edge(a, edgeId));

                    edgeId++;
                }
            }
        }

        // Detect a closed figure
        visited = new boolean[v];
        parent = new int[v];
        depth = new int[v];

        Arrays.fill(parent, -1);

        cycle = null;

        for (int i = 0; i < v; i++) {

            if (!visited[i]) {

                if (dfs(i, -1))
                    break;
            }
        }

        if (cycle == null) {

            System.out.println("Abandoned");
            return;
        }

        // Calculate Kalyan's figure
        double kalyanArea = polygonArea(cycle, points);

        double usedLength = polygonPerimeter(cycle, points);

        // Remaining stick length
        double remaining = Math.max(0,
                                   totalLength - usedLength);

        // Maximum theoretical area for remaining perimeter
        double computerArea =
                (remaining * remaining) / (4.0 * Math.PI);

        // Compare the areas
        if (computerArea > kalyanArea + 1e-7) {

            System.out.println("Computer");

        } else {

            System.out.println("Kalyan");
        }

        sc.close();
    }
}