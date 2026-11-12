package com.tcs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeSet;

public class ShapeCount {

    static Map<Integer, List<int[]>> vertical = new HashMap<>();
    static Map<Integer, List<int[]>> horizontal = new HashMap<>();

    // Check whether a complete line exists between l and r
    static boolean covers(List<int[]> list, int l, int r) {

        if (list == null) return false;

        list.sort((a, b) -> a[0] - b[0]);

        int current = l;

        for (int[] interval : list) {

            if (interval[1] < current)
                continue;

            if (interval[0] > current)
                return false;

            current = Math.max(current, interval[1]);

            if (current >= r)
                return true;
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        TreeSet<Integer> xs = new TreeSet<>();
        TreeSet<Integer> ys = new TreeSet<>();

        for (int i = 0; i < n; i++) {

            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();

            if (x1 == x2) {

                int low = Math.min(y1, y2);
                int high = Math.max(y1, y2);

                vertical.computeIfAbsent(x1,
                    k -> new ArrayList<>())
                    .add(new int[]{low, high});

                xs.add(x1);

            } else {

                int low = Math.min(x1, x2);
                int high = Math.max(x1, x2);

                horizontal.computeIfAbsent(y1,
                    k -> new ArrayList<>())
                    .add(new int[]{low, high});

                ys.add(y1);
            }
        }

        List<Integer> x = new ArrayList<>(xs);
        List<Integer> y = new ArrayList<>(ys);

        long count = 0;

        for (int i = 0; i < x.size(); i++) {
            for (int j = i + 1; j < x.size(); j++) {

                int left = x.get(i);
                int right = x.get(j);

                for (int p = 0; p < y.size(); p++) {
                    for (int q = p + 1; q < y.size(); q++) {

                        int bottom = y.get(p);
                        int top = y.get(q);

                        boolean a = covers(
                            vertical.get(left), bottom, top);

                        boolean b = covers(
                            vertical.get(right), bottom, top);

                        boolean c = covers(
                            horizontal.get(bottom), left, right);

                        boolean d = covers(
                            horizontal.get(top), left, right);

                        if (a && b && c && d) {
                            count++;
                        }
                    }
                }
            }
        }

        System.out.println(count);

        sc.close();
    }
}
