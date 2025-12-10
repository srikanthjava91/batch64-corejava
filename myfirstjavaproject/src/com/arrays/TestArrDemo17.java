package com.arrays;

import java.util.HashSet;
import java.util.Set;

public class TestArrDemo17 {

	public static void main(String[] args) {
		int[] n = { 10, 20, 30, 20, 10, 5, 10, 10 };
		Set<Integer> s = new HashSet<>();

		for (int a : n) {
			if (!s.add(a)) {
				System.out.println(a);
			}
		}

		System.out.println(s);

		System.out.println("*********");

		for (int i = 0; i < n.length; i++) {
			for (int j = i + 1; j < n.length; j++) {
				if (n[i] == n[j]) {
					System.out.print(n[i] + " ");
					break;
				}
			}
		}
	}

}
