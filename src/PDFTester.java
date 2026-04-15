public class PDFTester {
    public static void main(String[] args) {
        Runnable runnable = new NewState();
        Thread t = new Thread(runnable);
        t.start();
        System.out.println(t.getState());
    }
}
class NewState implements Runnable {
    public void run() {
        System.out.println("Thread ist mashallah");
    }
}
