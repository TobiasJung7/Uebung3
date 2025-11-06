package p2;

public class P2_Main {
	public static void main(String[] args) {
		int a = 50;
		int b = 50;
		int c = 100;
		int d = 4;

		d = 0;
		if (a == b) {
			d++;
		}
		if (a == b) {
			d++;
		} else if (a == c) {
			d++;
		}
		if (a + b >= c) {
			d++;
		}
		if (a + b + c >= 100)
			d++;
		System.out.println("Count:" + d);
		
	}
}