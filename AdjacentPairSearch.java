package com.codegnan.Recursion;

import java.util.Scanner;

public class AdjacentPairSearch {
	public static boolean checkPair(int[] arr, int i, int target) {
        if (i == arr.length-1) return false;
        if (arr[i] + arr[i+1] == target) return true;
        return checkPair(arr, i+1, target);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();

        if (checkPair(arr, 0, target))
            System.out.println("found");
        else
            System.out.println("not found");

        sc.close();
    }

}
