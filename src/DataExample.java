public class DataExample {
    public static void main(String[] args) {
        Data data = new Data();

        // Sender-Thread
        Thread sender = new Thread(() -> {
            String[] packets = {"Paket 1", "Paket 2", "Paket 3", "Ende"};
            for (String packet : packets) {
                data.send(packet);
                System.out.println("Gesendet: " + packet);
            }
        });

        // Empfänger-Thread
        Thread receiver = new Thread(() -> {
            for (int i = 0; i < 4; i++) {
                String received = data.receive();
                System.out.println("Empfangen: " + received);
            }
        });

        sender.start();
        receiver.start();
    }
}