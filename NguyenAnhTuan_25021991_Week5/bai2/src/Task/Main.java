package Task;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import Task.model.*;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo Hàng đợi khách hàng (Queue - FIFO)
        Queue<Customer> customerQueue = new LinkedList<>();

        Stack<Message> messageHistory = new Stack<>();

        Customer customerA = new Customer(1, "Khach A");
        Customer customerB = new Customer(2, "Khach B");

        customerQueue.offer(customerA);
        System.out.println("Da Them: " + customerA.toString() + " vao hang doi.");
        customerQueue.offer(customerB);
        System.out.println("Da Them: " + customerB.toString() + " vao hang doi.");

        handleCustomer(customerQueue, messageHistory);

        handleCustomer(customerQueue, messageHistory);

        handleCustomer(customerQueue, messageHistory);
    }

    public static void handleCustomer(Queue<Customer> queue, Stack<Message> history) {
        Customer currentCustomer = queue.poll();

        if (currentCustomer == null) {
            System.out.println("\n[!] Announcement: Khong con khach doi.");
            return;
        }

        System.out.println("\n>>> Processing: " + currentCustomer.toString());
        history.clear();

        sendMessage("Hello.", history);
        sendMessage("San pham cua ban dang duoc dong goi.", history);
        sendMessage("Ban co muon su dung ma giam gia khong?", history);

        System.out.println("Last Message (View Last): " + history.peek());

        // Tính năng Undo (Pop)
        System.out.println("Undo Last Message...");
        history.pop();

        System.out.println("Lich su tin nhan con lai: " + history.peek());
        System.out.println("Hoan tat ho tro cho " + currentCustomer.toString());
    }

    public static void sendMessage(String content, Stack<Message> history) {
        Message msg = new Message(content);
        history.push(msg);
        System.out.println("Sending: " + content);
    }
}