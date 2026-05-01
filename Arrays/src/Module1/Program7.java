/*How To Find The Index Of An Integer Array In Java.
*
*/
package Module1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Program7 {

	public static void main(String[] args) throws IOException {

		int[] a = { 7, 5, 3, 4, 11, 6, 17 };

		InputStreamReader reader = new InputStreamReader(System.in);

		BufferedReader buf = new BufferedReader(reader);

		System.out.println("Enter Element  of an array");
		String s = buf.readLine();

		int num = Integer.parseInt(s);

		for (int i = 0; i < a.length; i++) {
			if ( a[i]== num) {
				System.out.println("The index element of an array index is " + i);
			}
		}

	}

}
