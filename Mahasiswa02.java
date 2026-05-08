public class Mahasiswa02 {
    String nama;
    String nim;
    String kelas;
    double ipk;

    public Mahasiswa02(String nama, String nim, String kelas, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.kelas = kelas;
        this.ipk = ipk;
    }

    @Override
    public String toString() {
        return nama + "\t" + nim + "\t" + kelas + "\t" + ipk;
    }
}

class NodeMahasiswa02 {
    Mahasiswa02 data;
    NodeMahasiswa02 next;

    public NodeMahasiswa02(Mahasiswa02 data, NodeMahasiswa02 next) {
        this.data = data;
        this.next = next;
    }
}

class SLL {
    NodeMahasiswa02 head;
    NodeMahasiswa02 tail;

    boolean isEmpty() {
        return head == null;
    }

    public void print() {
        if (!isEmpty()) {
            NodeMahasiswa02 tmp = head;
            System.out.print("Isi Linked List:\t");
            while (tmp != null) {
                System.out.print(tmp.data + " ");
                tmp = tmp.next;
            }
            System.out.println();
        } else {
            System.out.println("Linked list kosong");
        }
    }

    public void addFirst(Mahasiswa02 input) {
        NodeMahasiswa02 ndInput = new NodeMahasiswa02(input, null);

        if (isEmpty()) {
            head = ndInput;
            tail = ndInput;
        } else {
            ndInput.next = head;
            head = ndInput;
        }
    }

    public void addLast(Mahasiswa02 input) {
        NodeMahasiswa02 ndInput = new NodeMahasiswa02(input, null);

        if (isEmpty()) {
            head = ndInput;
            tail = ndInput;
        } else {
            tail.next = ndInput;
            tail = ndInput;
        }
    }

    public void insertAfter(String key, Mahasiswa02 input) {
        NodeMahasiswa02 temp = head;

        while (temp != null) {
            if (temp.data.nama.equalsIgnoreCase(key)) {
                NodeMahasiswa02 ndInput = new NodeMahasiswa02(input, temp.next);
                temp.next = ndInput;
                if (ndInput.next == null) {
                    tail = ndInput;
                }
                return;
            }
            temp = temp.next;
        }
    }

    public void insertAt(int index, Mahasiswa02 input) {
        if (index < 0) {
            System.out.println("index salah");
        } else if (index == 0) {
            addFirst(input);
        } else {
            NodeMahasiswa02 temp = head;
            for (int i = 0; i < index - 1; i++) {
                if (temp == null) {
                    return;
                }
                temp = temp.next;
            }
            if (temp != null) {
                NodeMahasiswa02 ndInput = new NodeMahasiswa02(input, temp.next);
                temp.next = ndInput;
                if (ndInput.next == null) {
                    tail = ndInput;
                }
            }
        }
    }

    // mknv

    public void getData(int index) {
        NodeMahasiswa02 temp = head;
        for (int i = 0; i < index; i++) {
            if (temp == null) {
                break;
            }
            temp = temp.next;
        }
        if (temp != null) {
            System.out.println(temp.data);
        } else {
            System.out.println("Index tidak ditemukan");
        }
    }

    public int indexOf(String key) {
        NodeMahasiswa02 temp = head;
        int index = 0;
        while (temp != null && !temp.data.nama.equalsIgnoreCase(key)) {
            temp = temp.next;
            index++;
        }
        if (temp == null) {
            return -1;
        } else {
            return index;
        }
    }

    public void removeFirst() {
        if (isEmpty()) {
            System.out.println("Linked List masih Kosong, tidak dapat dihapus!!");
        } else if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
        }
    }

    public void removeLast() {
        if (isEmpty()) {
            System.out.println("Linked List masih Kosong, tidak dapat dihapus!!");
        } else if (head == tail) {
            head = tail = null;
        } else {
            NodeMahasiswa02 temp = head;
            while (temp.next != tail) {
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
        }
    }

    public void remove(String key) {
        if (isEmpty()) {
            System.out.println("Linked List masih Kosong, tidak dapat dihapus!!");
        } else {
            NodeMahasiswa02 temp = head;
            while (temp != null) {
                if (temp.data.nama.equalsIgnoreCase(key) && temp == head) {
                    removeFirst();
                    break;
                } else if (temp.next != null && temp.next.data.nama.equalsIgnoreCase(key)) {
                    temp.next = temp.next.next;
                    if (temp.next == null) {
                        tail = temp;
                    }
                    break;
                }
                temp = temp.next;
            }
        }
    }

    public void removeAt(int index) {
        if (index == 0) {
            removeFirst();
        } else {
            NodeMahasiswa02 temp = head;
            for (int i = 0; i < index - 1; i++) {
                if (temp == null) {
                    return;
                }
                temp = temp.next;
            }
            if (temp == null || temp.next == null) {
                return;
            }
            temp.next = temp.next.next;
            if (temp.next == null) {
                tail = temp;
            }
        }
    }
}