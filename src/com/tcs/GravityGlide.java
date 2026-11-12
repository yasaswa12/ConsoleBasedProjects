package com.tcs;

import java.util.ArrayList;
import java.util.Scanner;

public class GravityGlide {

    static class Slide {
        double x1, y1, x2, y2;
        int slope;

        Slide(double a, double b, double c, double d) {
            x1 = a;
            y1 = b;
            x2 = c;
            y2 = d;

            slope = ( (y2 - y1) / (x2 - x1) >0)? 1 : -1;
        }

        double minX() {
            return Math.min(x1, x2);
        }

        double maxX() {
            return Math.max(x1, x2);
        }

        boolean contains(double x, double y) {
            return x >= minX() - 1e-8 &&
                   x <= maxX() + 1e-8 &&
                   Math.abs(y - (y1 + slope * (x - x1))) < 1e-8;
        }

        double downhillX(double x) {
            return slope == 1 ? x - minX() : maxX() - x;
        }

        double endX() {
            return slope == 1 ? minX() : maxX();
        }

        double endY() {
            double ex = endX();
            return y1 + slope * (ex - x1);
        }
    }

    static final double EPS = 1e-8;

    static double[] intersection(Slide a, Slide b) {
        if (a.slope == b.slope)
            return null;

        double ca = a.y1 - a.slope * a.x1;
        double cb = b.y1 - b.slope * b.x1;

        double x = (cb - ca) /
                   (a.slope - b.slope);

        double y = a.y1 + a.slope * (x - a.x1);

        if (x < a.minX() - EPS ||
            x > a.maxX() + EPS ||
            x < b.minX() - EPS ||
            x > b.maxX() + EPS)
            return null;

        return new double[]{x, y};
    }

    static Slide getDownhillSlide(
            ArrayList<Slide> slides,
            double x, double y) {

        for (Slide s : slides) {
            if (s.contains(x, y) &&
                s.downhillX(x) > EPS) {
                return s;
            }
        }

        return null;
    }

    static int countSlides(
            ArrayList<Slide> slides,
            double x, double y) {

        int count = 0;

        for (Slide s : slides) {
            if (s.contains(x, y))
                count++;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Slide> slides = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            double x1 = sc.nextDouble();
            double y1 = sc.nextDouble();
            double x2 = sc.nextDouble();
            double y2 = sc.nextDouble();

            slides.add(new Slide(x1, y1, x2, y2));
        }

        double x = sc.nextDouble();
        double y = sc.nextDouble();
        double energy = sc.nextDouble();

        int limit = 10000;

        while (y > 0 && limit-- > 0) {

            // Step 1: Gravity pulls the ball downward
            double nextY = 0;
            boolean found = false;

            for (Slide s : slides) {

                if (x < s.minX() - EPS ||
                    x > s.maxX() + EPS)
                    continue;

                double sy = s.y1 + s.slope * (x - s.x1);

                if (sy < y - EPS && sy > nextY) {
                    nextY = sy;
                    found = true;
                }
            }

            y = nextY;

            if (!found)
                break;

            // Step 2: Check whether ball is stuck
            if (countSlides(slides, x, y) > 1) {

                double cost = x * y;

                if (energy < cost)
                    break;

                energy -= cost;
            }

            // Step 3: Find available downhill slide
            Slide current = getDownhillSlide(slides, x, y);

            if (current == null)
                continue;

            // Step 4: Move along the slide
            boolean moved = false;

            while (energy > EPS) {

                double ix = current.endX();
                double iy = current.endY();

                double nearest = Double.MAX_VALUE;
                double cx = ix, cy = iy;
                boolean contact = false;

                // Find nearest intersection
                for (Slide other : slides) {

                    if (other == current)
                        continue;

                    double[] p = intersection(current, other);

                    if (p == null)
                        continue;

                    double dist = Math.abs(p[0] - x);

                    if (dist > EPS &&
                        dist < nearest &&
                        current.downhillX(x) > EPS &&
                        (current.slope == 1
                            ? p[0] < x
                            : p[0] > x)) {

                        nearest = dist;
                        cx = p[0];
                        cy = p[1];
                        contact = true;
                    }
                }

                if (!contact) {
                    nearest = Math.abs(ix - x);
                }

                // Not enough energy to travel
                if (energy < nearest) {

                    double distance = energy;

                    x += (current.slope == 1
                            ? -distance : distance);

                    y -= distance;
                    energy = 0;
                    moved = true;
                    break;
                }

                // Travel to next point
                energy -= nearest;
                x = contact ? cx : ix;
                y = contact ? cy : iy;

                moved = true;

                if (!contact)
                    break;

                // Unlock at intersection
                double cost = x * y;

                if (energy < cost)
                    break;

                energy -= cost;

                // Continue in available downhill direction
                current = getDownhillSlide(slides, x, y);

                if (current == null)
                    break;
            }

            if (!moved)
                break;
        }

        System.out.println(
            Math.round(x) + " " + Math.round(y)
        );

        sc.close();
    }
}