package com.tcs;

import java.util.*;

public class MazeSolver {

    static class Point {
        double x, y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    static class Segment {
        Point a, b;
        List<Double> t = new ArrayList<>();

        Segment(int x1, int y1, int x2, int y2) {
            a = new Point(x1, y1);
            b = new Point(x2, y2);
            t.add(0.0);
            t.add(1.0);
        }
    }

    static List<Segment> segments = new ArrayList<>();
    static Map<String, Integer> ids = new HashMap<>();
    static List<Point> points = new ArrayList<>();
    static List<Set<Integer>> graph = new ArrayList<>();

    static String key(double x, double y) {
        return Math.round(x * 100) + "," +
               Math.round(y * 100);
    }

    static int getId(double x, double y) {
        x = Math.round(x * 100) / 100.0;
        y = Math.round(y * 100) / 100.0;

        String k = key(x, y);

        if (!ids.containsKey(k)) {
            int id = points.size();
            ids.put(k, id);
            points.add(new Point(x, y));
            graph.add(new HashSet<>());
        }

        return ids.get(k);
    }

    static double cross(double ax, double ay,
                        double bx, double by) {
        return ax * by - ay * bx;
    }

    static void findIntersections() {
        for (int i = 0; i < segments.size(); i++) {
            for (int j = i + 1; j < segments.size(); j++) {

                Segment s = segments.get(i);
                Segment t = segments.get(j);

                double rx = s.b.x - s.a.x;
                double ry = s.b.y - s.a.y;

                double sx = t.b.x - t.a.x;
                double sy = t.b.y - t.a.y;

                double den = cross(rx, ry, sx, sy);

                if (Math.abs(den) < 1e-9)
                    continue;

                double qx = t.a.x - s.a.x;
                double qy = t.a.y - s.a.y;

                double u = cross(qx, qy, rx, ry) / den;
                double v = cross(qx, qy, sx, sy) / den;

                if (u >= -1e-9 && u <= 1 + 1e-9 &&
                    v >= -1e-9 && v <= 1 + 1e-9) {

                    s.t.add(v);
                    t.t.add(u);
                }
            }
        }
    }

    static double distance(Point a, Point b) {
        return Math.hypot(a.x - b.x, a.y - b.y);
    }

    static void buildGraph() {

        for (Segment s : segments) {

            Collections.sort(s.t);

            List<Integer> nodes = new ArrayList<>();

            for (double v : s.t) {

                double x = s.a.x + v * (s.b.x - s.a.x);
                double y = s.a.y + v * (s.b.y - s.a.y);

                int id = getId(x, y);

                if (nodes.isEmpty() ||
                    nodes.get(nodes.size() - 1) != id) {
                    nodes.add(id);
                }
            }

            for (int i = 0; i + 1 < nodes.size(); i++) {

                int u = nodes.get(i);
                int v = nodes.get(i + 1);

                if (u != v) {
                    graph.get(u).add(v);
                    graph.get(v).add(u);
                }
            }
        }
    }

    static int[] color;
    static int[] parent;
    static List<Integer> cycle = null;

    static boolean dfs(int u, int p) {

        color[u] = 1;
        parent[u] = p;

        for (int v : graph.get(u)) {

            if (v == p)
                continue;

            if (color[v] == 0) {

                if (dfs(v, u))
                    return true;

            } else if (color[v] == 1) {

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

        color[u] = 2;
        return false;
    }

    static double getArea() {

        double area = 0;
        int n = cycle.size();

        for (int i = 0; i < n; i++) {

            Point a = points.get(cycle.get(i));
            Point b = points.get(cycle.get((i + 1) % n));

            area += a.x * b.y - b.x * a.y;
        }

        return Math.abs(area) / 2.0;
    }

    static double getPerimeter() {

        double perimeter = 0;
        int n = cycle.size();

        for (int i = 0; i < n; i++) {

            Point a = points.get(cycle.get(i));
            Point b = points.get(cycle.get((i + 1) % n));

            perimeter += distance(a, b);
        }

        return perimeter;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double totalLength = 0;

        for (int i = 0; i < n; i++) {

            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();

            Segment s = new Segment(x1, y1, x2, y2);

            segments.add(s);

            totalLength += distance(s.a, s.b);
        }

        findIntersections();
        buildGraph();

        color = new int[points.size()];
        parent = new int[points.size()];
        Arrays.fill(parent, -1);

        boolean found = false;

        for (int i = 0; i < points.size(); i++) {

            if (color[i] == 0 && dfs(i, -1)) {
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Abandoned");
            return;
        }

        double kalyanArea = getArea();

        double usedLength = getPerimeter();

        double remainingLength = totalLength - usedLength;

        double computerArea =
            (remainingLength * remainingLength) /
            (4.0 * Math.PI);

        if (kalyanArea > computerArea) {
            System.out.println("Kalyan");
        } else {
            System.out.println("Computer");
        }

        sc.close();
    }
}