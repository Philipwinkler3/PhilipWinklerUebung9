package P1;
import java.util.Random;
public class P1_main {

	public static int[] randomArray(int x) {
        Random r = new Random();
        int[] a = new int[x];
        for (int i = 0; i < x; i++) {
            a[i] = r.nextInt();
        }
        return a;
    }
	
	

}
