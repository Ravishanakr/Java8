/*find the sum and average of given array
*/
package Module1;

public class Program4 {

	public static void main(String[] args) {

		int a[] = { 4, 9, 1 };
		int sum = 0;
		for (int i = 0; i < a.length; i++)

		{

			sum = sum + a[i];
		}

		System.out.println("The sum is "+sum);

		int avg = sum / a.length;
		System.out.println("The avg is "+avg);

	}

}
