package com.tcs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class SmallestRegion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] rect = new int[n][4];

        // Read coloured rectangles
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 4; j++) {
                rect[i][j] = sc.nextInt();
            }
        }

        // Read outer paper coordinates
        int px1 = sc.nextInt();
        int py1 = sc.nextInt();
        int px2 = sc.nextInt();
        int py2 = sc.nextInt();

        ArrayList<Integer> xPoints = new ArrayList<>();
        ArrayList<Integer> yPoints = new ArrayList<>();

        // Outer boundaries
        xPoints.add(px1);
        xPoints.add(px2);

        yPoints.add(py1);
        yPoints.add(py2);

        // Find all valid vertical folds
        for (int x = px1 + 1; x < px2; x++) {

            boolean valid = true;

            for (int i = 0; i < n; i++) {

                if (x > rect[i][0] && x < rect[i][2]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                xPoints.add(x);
            }
        }

        // Find all valid horizontal folds
        for (int y = py1 + 1; y < py2; y++) {

            boolean valid = true;

            for (int i = 0; i < n; i++) {

                if (y > rect[i][1] && y < rect[i][3]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                yPoints.add(y);
            }
        }

        // Sort fold positions
        Collections.sort(xPoints);
        Collections.sort(yPoints);

        // Find minimum width
        int minWidth = Integer.MAX_VALUE;

        for (int i = 1; i < xPoints.size(); i++) {

            int gap = xPoints.get(i) - xPoints.get(i - 1);

            minWidth = Math.min(minWidth, gap);
        }

        // Find minimum height
        int minHeight = Integer.MAX_VALUE;

        for (int i = 1; i < yPoints.size(); i++) {

            int gap = yPoints.get(i) - yPoints.get(i - 1);

            minHeight = Math.min(minHeight, gap);
        }

        // Minimum possible region area
        long answer = (long) minWidth * minHeight;

        System.out.println(answer);

        sc.close();
    }
}