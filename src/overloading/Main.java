package overloading;

class Calculatrice {
	// Addition de deux entiers
	public int addition(int a, int b) {
		return a + b;
	}

	// Surcharge : addition de trois entiers
	public int addition(int a, int b, int c) {
		return a + b + c;
	}

	// Surcharge : addition de deux doubles
	public double addition(double a, double b) {
		return a + b;
	}
}

public class Main {
	public static void main(String[] args) {
		Calculatrice calc = new Calculatrice();

		System.out.println(calc.addition(2, 3)); // 5
		System.out.println(calc.addition(2, 3, 4)); // 9
		System.out.println(calc.addition(2.5, 3.5)); // 6.0
	}
}
