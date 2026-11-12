package com.tcs;

import java.util.Scanner;

public class RasikhBox {

    // Rotate matrix 90 degrees clockwise
    static char[][] rotateRight(char[][] a) {
        int m = a.length;
        int n = a[0].length;

        char[][] b = new char[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                b[j][m - 1 - i] = a[i][j];
            }
        }
        return b;
    }

    // Rotate matrix 90 degrees anticlockwise
    static char[][] rotateLeft(char[][] a) {
        int m = a.length;
        int n = a[0].length;

        char[][] b = new char[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                b[n - 1 - j][i] = a[i][j];
            }
        }
        return b;
    }

    // Apply gravity downwards
    static void gravity(char[][] a) {
        int m = a.length;
        int n = a[0].length;

        for (int j = 0; j < n; j++) {
            int pos = m - 1;

            for (int i = m - 1; i >= 0; i--) {
                if (a[i][j] == '*') {
                    a[pos][j] = '*';
                    pos--;
                }
            }

            while (pos >= 0) {
                a[pos][j] = '.';
                pos--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        char[][] a = new char[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.next().charAt(0);
            }
        }

        int k = sc.nextInt();

        for (int i = 0; i < k; i++) {
            String direction = sc.next();

            if (direction.equalsIgnoreCase("right")) {
                a = rotateRight(a);
            } else if (direction.equalsIgnoreCase("left")) {
                a = rotateLeft(a);
            }

            gravity(a);
        }

        // Print final matrix
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }

        sc.close();
    }
}