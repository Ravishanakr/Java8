/*
 Sorting of an array
*/
package Module1;

// Ascending order 0, 1, 2, 3, 4, 5, 6, and so on
//Descending order 10, 9, 8, 7, 6, 5, 4, 3, 2, 1

public class Program1 {

	public static void main(String[] args) {

		int a[] = { 4, 5, 1 };
		int temp = 0;

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a.length; j++) {

				if (a[i] < a[j]) {

					temp = a[i];
					a[i] = a[j];
					a[j] = temp;

				}

			}
		}

		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}

	}

}
