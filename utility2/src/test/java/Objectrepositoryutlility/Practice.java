package Objectrepositoryutlility;

import java.io.IOException;

import com.comcast.generic.fileutility.Fileutility;

public class Practice {
	public static void main(String[] args) throws IOException {
		Fileutility flib=new Fileutility();
	String un	=flib.getDataFromPropertiesFile("username");
		String psw = flib.getDataFromPropertiesFile("password");
		System.out.println(un);
		System.out.println(psw);
	}

}
