package jspiders;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class client {
    public static void main(String[] args) throws Exception

    {

        Socket s=new Socket ("localhost",3333);

        DataOutputStream dou =new DataOutputStream(s.getOutputStream());
        DataInputStream din = new DataInputStream(s.getInputStream());

        BufferedReader br= new BufferedReader (new InputStreamReader(System.in));
        String s1="",s2="";
        while(! s1.equals("stop")) {

            System.out.println(" server says :"+s2);

            System.out.println("client :");

            s1=br.readLine();
            dou.writeUTF(s1);

            dou.flush();
            s2=din.readUTF();




        }
        dou.close();
        din.close();
        br.close();
        s.close();

    }
}


