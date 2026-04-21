package jobsheet9.Percobaan2;

public class StackKonversi23 {
    int[] data;
    int top;
    int size = 32;

    public StackKonversi23() {
        data = new int[size];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(int x) {
        top++;
        data[top] = x;
    }

    public int pop() {
        int x = data[top];
        top--;
        return x;
    }
}