/*find the even and odd elements of given array
*/
package Module1;

public class Program3 {

	public static void main(String[] args) {

		int a[] = { 4, 9, 1, 12 };

		for (int j = 0; j < a.length; j++) {
			if (a[j] % 2 == 0) {
				System.out.println("even elements " + a[j]);
			} else {
				System.out.println("odd elements " + a[j]);

			}
		}

	}

}
