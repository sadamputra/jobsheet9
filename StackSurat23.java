package jobsheet9.Latihan;

public class StackSurat23 {
    Surat23[] stack;
    int size;
    int top;

    public StackSurat23(int size) {
        this.size = size;
        stack = new Surat23[size];
        top = -1;
    }

    public boolean isFull() {
        return top == size - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(Surat23 s) {
        if (!isFull()) {
            top++;
            stack[top] = s;
            System.out.println("Surat berhasil ditambahkan.");
        } else {
            System.out.println("Stack penuh!");
        }
    }

    public Surat23 pop() {
        if (!isEmpty()) {
            Surat23 s = stack[top];
            top--;
            return s;
        } else {
            System.out.println("Tidak ada surat.");
            return null;
        }
    }

    public Surat23 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong!");
            return null;
        }
    }

    // 🔍 Cari surat berdasarkan nama
    public void cari(String nama) {
        boolean ketemu = false;

        for (int i = top; i >= 0; i--) {
            if (stack[i].namaMahasiswa.equalsIgnoreCase(nama)) {
                System.out.println("Surat ditemukan:");
                System.out.println("ID: " + stack[i].idSurat);
                System.out.println("Nama: " + stack[i].namaMahasiswa);
                System.out.println("Kelas: " + stack[i].kelas);
                System.out.println("Jenis: " + stack[i].jenisIzin);
                System.out.println("Durasi: " + stack[i].durasi);
                ketemu = true;
                break;
            }
        }

        if (!ketemu) {
            System.out.println("Surat tidak ditemukan.");
        }
    }
}