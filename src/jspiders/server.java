package jspiders;

import java.io.*;

import java.net.*;

public class server {
    public static void main(String[] args)  throws IOException {
        ServerSocket s=new ServerSocket(3333);//present in net package

        Socket acc=s.accept();//present in server socket class
        System.out.println("connection established");

        DataOutputStream dou=new DataOutputStream(acc.getOutputStream());// write the data
        DataInputStream din=new DataInputStream(acc.getInputStream());//read the data
        BufferedReader br= new BufferedReader (new InputStreamReader(System.in));

        String s1="",s2="";

        while(!s1.equals("stop")) {

            s1=din.readUTF();
            System.out.println("client says :"+s1);

            s2= br.readLine();

            dou.writeUTF(s2);
            dou.flush();




        }
        dou.close();
        din.close();
        br.close();
        s.close();
        acc.close();
    }

}


