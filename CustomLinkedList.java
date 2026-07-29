public class CustomLinkedList {
    private Node head;
    private Node tail;
    private Node current;//menunjuk lagu yang sedang diputar

    public CustomLinkedList(){
        this.head = null;
        this.tail = null;
        this.current = null;
    }

    //Menambahkan lagu ke akhir playlist
    public void addSong(String title, String artist){
        Song newSong = new Song(title, artist);
        Node newNode = new Node(newSong);

        if(head == null){
            head = newNode;
            tail = newNode;
            current = newNode; //lagu pertama langsung aktif
        }else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println("✓ Berhasil menambahkan:" + artist);

    }

    //memutar lagu berikutnya
    public void nextSong(){
        if(current == null){
            System.out.println("✗ Playlist kosong!");
        }else if(current.next != null){
            current = current.next;
            System.out.println("◀ Memutar: " + current.song);
        }else{
            System.out.println("ℹ Ini adalah lagu pertama di playlist.");
        }
    }

    //memutar lagu sebelumnya
    public void prevSong(){
        if (current == null){
            System.out.println("✗ Playlist kosong!");
        }else if(current.prev != null){
            System.out.println("◀ Memutar: " + current.song);
        }else{
            System.out.println("ℹ Ini adalah lagu pertama di playlist.");
        }
    }

    //mneampilkan lagu yang sedang diputar
    public void displayCurrent(){
        if(current != null){
            System.out.println("🎵 Now Playing: " + current.song);
        }else{
            System.out.println("🎵 Tidak ada lagu yang diputar (Playlist kosong).");
        }
    }

    //menampilkan seluruh playlist
    public void displayPlayList(){
        if(head == null){
            System.out.println("(Playlist masih kosong)");
            return;
        }
        System.out.println("\n---- DAFTAR PLAYLIST ----");
        Node temp = head;
        int index = 1;
        while(temp != null){
            String marker = (  temp == current) ? "[Sedang Diputar]" : "";
            System.out.println(index + ". " + temp.song + marker);
            temp = temp.next; //Geser ke Node berkikutnya
            index++;
        }

    }
}
