public class Task1 {
    public static void main(String[] args) {
        NumberStack s = new NumberStack();
        s.push(1);
        s.push(2);
        s.push(3);

        s.set(0, 99);

        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
    }
}