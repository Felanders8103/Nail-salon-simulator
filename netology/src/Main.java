import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        List<String> firstClients = List.of("Anya", "Sveta", "Olya", "Alexandra",
               "Ruslana", "Olesya", "Vika");

        Queue<String> clients = new LinkedList<>();
        for (String str : firstClients) {
            clients.offer(str);
        }
        while (!clients.isEmpty()) {
            String name = clients.peek();
            clients.poll();
            System.out.println(name + " сделал(а) новый маникюр.");
            if (Math.random() < 0.5) {
                clients.offer("a friend of " + name);
            }
        }
    }
}