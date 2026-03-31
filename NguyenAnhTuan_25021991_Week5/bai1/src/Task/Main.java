package Task;

public class Main {

    public static void main(String[] args) {
        useString();
        useStringBuffer();

        String text = "Java is powerful. Do you love Java? Yes, Java is great! Let's learn Java.";
        contentAnalysis(text);
    }

    public static void useString() {
        long startTime = System.currentTimeMillis();
        String result = "";
        for (int i = 0; i < 100000; ++i) {
            result += "Hello";
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Thoi gian dung String (+): " + (endTime - startTime) + " ms");
    }

    public static void useStringBuffer() {
        long startTime = System.currentTimeMillis();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < 100000; ++i) {
            sb.append("Hello");
        }
        String result = sb.toString();
        long endTime = System.currentTimeMillis();
        System.out.println("Thoi gian dung StringBuffer: " + (endTime - startTime) + " ms");
    }

    // Hàm 3: Phân tích nội dung
    public static void contentAnalysis(String text) {
        System.out.println("\n--- Phan tich noi dung ---");
        System.out.println("Van ban goc: " + text);

        String[] sentences = text.split("[.!?]");
        int sentenceCount = 0;
        for (String s : sentences) {
            if (!s.trim().isEmpty()) {
                sentenceCount++;
            }
        }
        System.out.println("So luong cau: " + sentenceCount);

        StringBuffer sb = new StringBuffer(text);
        String target = "Java";
        String replacement = "Python";

        int index = sb.indexOf(target);
        while (index != -1) {
            sb.replace(index, index + target.length(), replacement);
            index = sb.indexOf(target, index + replacement.length());
        }

        System.out.println("Sau khi thay the: " + sb.toString());
    }
}