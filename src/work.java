import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class work {
	static Scanner s = new Scanner(System.in);
String dosyayolu ="C:\\Users\\umutk\\OneDrive\\Masaüstü\\Yeni Metin Belgesi.txt";

	void Notekle() {
		System.out.println("Eklicen Not:");
		String d = s.nextLine();
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(dosyayolu,true))) {
		    bw.write(d);
		    bw.newLine();
		     /*bunu niye ekliyoz sor.*/
		} catch (IOException e) {
		    System.out.println("Hata: " + e.getMessage());
		}
	}
	
	
	
	
    void Listele() {
    	
		try (BufferedReader br = new BufferedReader(new FileReader(dosyayolu))) {
			String line;
			while ((line = br.readLine()) != null) {
			    System.out.println(line);
			}} catch (IOException e) {
			    System.out.println("Hata: " + e.getMessage());
			}
			
			

		}

    
    
    void Arama() {
    	  System.out.print("\n🔎 Aranacak kelime: ");
          String aranan = s.nextLine().toLowerCase();
    	int satirNo =0;
    	boolean bulundu= false;
    	try (BufferedReader br = new BufferedReader(new FileReader(dosyayolu))) {
            String satir;

            while ((satir = br.readLine()) != null) {
                satirNo++;

                if (satir.toLowerCase().contains(aranan)) {
                    System.out.println("→ " + satirNo + ". satır: " + satir);
                    bulundu = true;
                }
            }

            if (!bulundu) {
                System.out.println("⚠️ Aranan kelime bulunamadı.");
                
            }

        } catch (IOException e) {
            System.out.println("❌ Dosya okunamadı veya bulunamadı.");
        }
 	
    }
    
    
   
    


}


