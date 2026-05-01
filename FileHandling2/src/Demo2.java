import java.io.FileInputStream;
import java.io.IOException;

public class Demo2 {

	public static void main(String[] args) throws IOException {

		FileInputStream f = new FileInputStream("abc.txt");

		int read = f.available();

		byte[] b = new byte[read];

		int read2 = f.read(b);
		System.out.println(read2);

		String s = new String(b);

		System.out.println(s);
		f.close();

	}

}
