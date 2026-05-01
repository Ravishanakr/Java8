import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo3 {

	public static void main(String[] args) throws IOException {

		FileInputStream f = new FileInputStream("abc.txt");

		int x = f.available();

		byte[] b = new byte[x];

		f.read(b);

		String s = new String(b);

		System.out.println(s);

		FileOutputStream fos = new FileOutputStream("xyz.txt");

		fos.write(b);

	}

}
