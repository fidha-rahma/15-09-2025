import java.util.Scanner;

public class PerulanganTebakAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int AngkaRahasia = 16;
        int angka;
        do {
            System.out.println("masukkan angka yang anda tebak: ");   
            angka = input.nextInt();  

        } while (angka != AngkaRahasia);
        System.out.println("Selamat Tebakan Anda Benar: " + AngkaRahasia);
        
        }
    }
    

