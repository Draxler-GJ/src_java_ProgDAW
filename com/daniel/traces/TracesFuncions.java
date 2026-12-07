package com.daniel.traces;

public class TracesFuncions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TracesFuncions programa = new TracesFuncions();
		programa.inici();
	}

	public void inici() {
		traça01();
		System.out.println("==================");
		traça02();
		System.out.println("==================");
		traça03();
		System.out.println("==================");
		traça04();
		System.out.println("\n==================");
		traça05();
	}

	// TRAÇA 01
	public int f1(int n) {
		return ++n;
	}

	public int f2(int[] array, int k) {
		int suma = 0;
		for (int i = 0; i < array.length; i++) {
			array[k] += k;
			suma += array[i];
		}
		return suma;
	}

	public void traça01() {
		int x = 5, i = 0, z = 0;
		int[] vector = new int[x];
		while (i < vector.length)
			vector[vector.length - 1 - i] = f1(i++);

		for (int j = 0; j < vector.length; j++)
			z = f2(vector, j);

		for (int valor : vector)
			System.out.print(valor + " ");
		System.out.println(z);
	}

	// TRAÇA 02
	public String[][] matrix(char c, int n) {
		String[][] m = new String[n][n];
		int i = 0, j = 0;
		for (String[] s1 : m) {
			j = 0;
			for (String s2 : s1) {
				m[i][j] = "" + c++;
				j++;
			}
			i++;
		}
		return m;
	}

	public String d(String[][] m) {
		String s = "";
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if ((i + j) % 2 == 0)
					s = m[i][j] + s + j;
			}
		}
		return s;
	}

	public void traça02() {
		String[][] matriu = matrix('m', 'm' - 'j');
		System.out.println(d(matriu));
	}

	// TRAÇA 03

	public int h(int n) {
		int x = 0;
		for (int i = 0; i < n; i++)
			x += i;
		return x;
	}

	public String g(int n) {
		String v = "aeiou", s = "";
		for (int i = 0; i < n; i++) {
			s += v.substring(0, i);
		}
		return s;
	}

	public int f(String s) {
		int z = 0;
		String[] v = s.split("e");
		for (int i = 0; i < v.length; i++)
			z += v[i].length() * Math.powExact(10, i);
		return z;
	}

	public void traça03() {
		System.out.println(f(g(h(4))));
	}

	// TRAÇA 04

	public String p(String s) {
		return s + ">" + s.toUpperCase();
	}

	public String i(String s) {
		return s.substring(s.length(), s.length());
	}

	public void r(String s) {
		for (int i = 0; i < s.length(); i++) {
			if (i % 2 == 0)
				System.out.print(p("" + s.charAt(i)));
			else
				System.out.print(i("" + s.charAt(i)));
		}
	}

	public void traça04() {
		r("tronc");
	}

	// TRAÇA 05
	public boolean fun(int[] a, String s) {
		int n = s.length();
		String s1 = "";
		for (int i = 0; i < n; i++) {
			switch (i) {
			case 0, 1, 2:
				s1 += s.charAt((i + a[0]) % s.length());
				break;
			default:
				s1 += s.charAt((i + a[0] + 1) % s.length());
			}
		}
		System.out.println(s1);
		if (++a[0] == 5)
			return false;
		else
			return true;
	}

	public void traça05() {
		boolean b = true;
		int[] a = { 0 };
		String s = "*>+-<";
		while (b) {
			b = fun(a, s);
		}
	}
}
