public class NumberWrapper {
    private int value;

    public NumberWrapper(int value) {
        this.value = value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void swap(NumberWrapper other) {
        int tmp = this.value;
        setValue(other.value);
        other.setValue(tmp);
    }

    public static void swap(NumberWrapper a, NumberWrapper b) {
        NumberWrapper tmp = a;
        a = b;
        b = tmp;
    }

    public static void main(String[] args) {
        NumberWrapper n1 = new NumberWrapper(5);
        NumberWrapper n2 = new NumberWrapper(10);
        NumberWrapper.swap(n1, n2);
        System.out.println(n1.getValue());
        System.out.println(n2.getValue());
        n1.swap(n2);
        System.out.println(n1.getValue());
        System.out.println(n2.getValue());
    }
}
