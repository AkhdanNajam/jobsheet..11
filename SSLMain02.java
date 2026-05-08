public class SSLMain02 {
    public static void main(String[] args) {
        SLL sll = new SLL();

        Mahasiswa02 mhs1 = new Mahasiswa02("Alvaro", "24212200", "1A", 4.0);
        Mahasiswa02 mhs2 = new Mahasiswa02("Bimon", "23212201", "2B", 3.8);
        Mahasiswa02 mhs3 = new Mahasiswa02("Cintia", "22212202", "3C", 3.5);
        Mahasiswa02 mhs4 = new Mahasiswa02("Dirga", "21212203", "4D", 3.6);

        sll.addFirst(mhs4);
        sll.addLast(mhs1);
        sll.insertAfter("Dirga", mhs3);
        sll.insertAt(2, mhs2);

        int index = 1;
        System.out.println("data index 1 : ");
        sll.getData(index);

        System.out.println("data mahasiswa an Bimon berada pada index : " + sll.indexOf("bimon"));
        System.out.println();

        sll.removeFirst();
        sll.removeLast();
        sll.print();
        sll.removeAt(0);
        sll.print();
    }
}