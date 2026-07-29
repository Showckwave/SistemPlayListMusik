import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        CustomLinkedList playList = new CustomLinkedList();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        //lagu Awal (Dummy Data)
        playList.addSong("Beuaty And A Beat", "Justin Bieber");
        playList.addSong("Aku Milikkmu", "Dewa19");
        playList.addSong("Separuh Aku", "Noah");

        System.out.println("\n=======================================");
        System.out.println("    PEMUTAR MUSIK (LINKED LIST CLI)"    );
        System.out.println("=======================================");

        while(running){
            System.out.println("\n==================================");
            playList.displayCurrent();
            System.out.println("==================================");
            System.out.println("1. Next Song (▶▶)");
            System.out.println("2. Previous Song (◀◀)");
            System.out.println("3. Tambah Lagu Baru");
            System.out.println("4. Lihat Seluruh Playlist");
            System.out.println("5. Keluar");
            System.out.print("Pilih opsi (1-5): ");

            int choice =scanner.nextInt(); //consume newline

            switch(choice){
                case 1:
                    playList.nextSong();
                    break;
                case 2:
                    playList.prevSong();
                    break;
                case 3:
                    System.out.print("Masukkan Judul Lagu: ");
                    String title = scanner.nextLine();
                    System.out.print("Masukkan Nama Penyanyi: ");
                    String artist = scanner.nextLine();
                    playList.addSong(title, artist);
                    break;
                case 4:
                    playList.displayPlayList();
                    break;
                case 5:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan Music Player!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

        }
        scanner.close();

    }
    
}
