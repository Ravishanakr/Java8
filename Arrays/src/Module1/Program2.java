/*find the second largest element in the array  
*/
package Module1;

public class Program2 {

	public static void main(String[] args) {

		int a[] = { 4, 9, 1 };
		int temp = 0;

		for (int i = 0; i < a.length; i++) {

			for (int j = i; j < a.length; j++) {

				if (a[i] < a[j]) {

					temp = a[i];
					a[i] = a[j];
					a[j] = temp;

				}

			}
		}

		for (int i = 1; i < a.length; i++) {
			System.out.print("The second largest number in array "+a[i]);
			break;
		}

	}

}
