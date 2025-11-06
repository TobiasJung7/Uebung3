package p1;

public class P1_Main {
	public static void main(String[] args) {
int dice = 5;
	
	if (dice == 1 ^ dice == 4)
		System.out.println("win!");
	
	else if (dice == 5)
		System.out.println("draw");
	else if (dice == 2)
		System.out.println("lose");
	
	else
		System.out.println("unclear");
		
}

}
