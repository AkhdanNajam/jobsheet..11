class Mahasiswa {
    String nama;
    String nim;

    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    public String toString() {
        return nama + " (" + nim + ")";
    }
}

class Node {
    Mahasiswa data;
    Node next;

    public Node(Mahasiswa data) {
        this.data = data;
        this.next = null;
    }
}

public class QueueLinkedList {
    Node front;
    Node rear;
    int size;
    int max;

    public QueueLinkedList(int max) {
        this.max = max;
        size = 0;
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == max;
    }

    void enqueue(Mahasiswa mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh!");
            return;
        }

        Node newNode = new Node(mhs);

        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
        System.out.println("Mahasiswa berhasil masuk antrian.");
    }

    void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return;
        }

        System.out.println("Memanggil: " + front.data);

        front = front.next;
        size--;

        if (front == null) {
            rear = null;
        }
    }

    void peekFront() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("Antrian terdepan: " + front.data);
        }
    }

    void peekRear() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("Antrian terakhir: " + rear.data);
        }
    }

    void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan.");
    }

    void printQueue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            Node temp = front;
            System.out.println("Daftar Antrian:");
            while (temp != null) {
                System.out.println("- " + temp.data);
                temp = temp.next;
            }
        }
    }

    void jumlahAntrian() {
        System.out.println("Jumlah mahasiswa mengantre: " + size);
    }
}