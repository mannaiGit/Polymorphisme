package overriding;

class Animal {
	public void parler() {
		System.out.println("L’animal fait un bruit");
	}
}

class Chien extends Animal {
	@Override
	public void parler() {
		System.out.println("Le chien aboie ?");
	}
}

class Chat extends Animal {
	@Override
	public void parler() {
		System.out.println("Le chat miaule ?");
	}
}

public class Main {
	public static void main(String[] args) {
		Animal a1 = new Chien();
		Animal a2 = new Chat();

		a1.parler(); // Le chien aboie
		a2.parler(); // Le chat miaule
	}
}
