import java.util.Scanner; 

public class soal1{
    public static void main(String[] args){
        Scanner myObj = new Scanner(System.in);

        System.out.println("Masukkan Angka : ");

        try{
            long T = myObj.nextLong();

            System.out.println("\n" +T+ " dapat dimuat dalam : \n");

            if(T > Byte.MIN_VALUE && T < Byte.MAX_VALUE){
                System.out.println("* Byte");
            }

            if(T > Short.MIN_VALUE && T < Short.MAX_VALUE){
                System.out.println("* Short");
            }

            if(T > Integer.MIN_VALUE && T < Integer.MAX_VALUE){
                System.out.println("* int");
            }

            if(T > Long.MIN_VALUE && T < Long.MAX_VALUE){
                System.out.println("* Long");
            }

        }
        catch(Exception e){
            String wronginput = myObj.next();
                System.out.println("Tidak bisa dimuat dimanapun");
        }
    }
}