//tasnim Kahafagy  2221191299 Lab7 software
public class Array {
	private static int[] B;
	
	public Array() {
		B = new int[100];
	}
	public void setArray(int[] v) {
		B=v;
	}
	public int OCCUR(int key) {
		int count = 0;
		for (int i = 0; i < B.length; i++) {
			if(B[i]==key) {
				count++;
			}
		}
		return count;
	}
}
