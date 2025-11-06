package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 5;
		int fix = 2;
		int wartend = 2;
		boolean istVoll = true;


		if (fix < max && wartend > 0) {
			while (wartend > 0 && fix < max) {
				wartend--;
				fix++;
			}
		}
		if (fix == max) {
			istVoll = true;
		} else
			istVoll = false;
		
		System.out.println("wartend: " + wartend);
		System.out.println("fix: " + fix);
		System.out.println("max: " + max);
		System.out.println("istVoll: " + istVoll);
	}
}
