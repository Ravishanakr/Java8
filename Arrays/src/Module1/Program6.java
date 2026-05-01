/*remove duplicates of array using collections
*/
package Module1;

import java.util.HashSet;
import java.util.Set;

public class Program6 {

	public static void main(String[] args) {

		int[] a = { 4, 5, 6, 4, 5, 6 };

		Set<Integer> s = new HashSet<>();

		for (int i = 0; i < a.length; i++) {

			s.add(a[i]);
		}

		int[] res = new int[s.size()];

		int i = 0;

		for (int value : s) {
			res[i] = value;
			i++;

		}

		for (int j = 0; j < res.length; j++) {

			System.out.println(res[j]);
		}

	}

}
