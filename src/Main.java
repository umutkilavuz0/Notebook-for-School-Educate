import java.util.Scanner;

public class Main {
	static Scanner a = new Scanner(System.in);
	public static void main(String[] args) {
		while (true) {
System.out.println("Yapmak İstediğiniz İşlemi Seçin :");
int secim = a.nextInt();
a.nextLine(); 
work a = new work();
switch(secim) {
case 1 -> a.Notekle();
case 2 -> a.Listele();
case 3-> a.Arama();
case 4 -> {
	System.out.println("Görüşürüz");
return;

}
 default -> System.out.println("Geçersiz Seçim");
}

		
	}
	}
}
