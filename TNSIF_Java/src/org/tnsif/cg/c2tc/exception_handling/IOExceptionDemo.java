package org.tnsif.cg.c2tc.exception_handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionDemo {
	
	public static void main(String[] args)
	{
		try {
			BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\C Dhanush\\Desktop\\demodemo.txt"));
			String data=" ";
			while((data=br.readLine())!=null)
			{
				System.out.println(data);
			}
			br.close();
		}
		catch(IOException e) {
			System.out.println(e);
		}

	}

}
