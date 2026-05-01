/*remove duplicates of array
*/
package Module1;

import java.util.Arrays;

public class Program5 {

	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 1, 2, 3 };
		int k = 0;
		int[] res = new int[a.length];

		Arrays.sort(a);
		

		for (int i = 0; i < a.length - 1; i++) {

			if (a[i] != a[i + 1]) {

				res[k++] = a[i];
			}
		
		}
		res[k++] = a[a.length - 1];

		for (int i = 0; i < k; i++) {

			System.out.println(res[i]);
		}
	}
}
