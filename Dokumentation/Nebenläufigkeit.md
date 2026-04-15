# Nebenläufigkeit

# **Teil A: Grundlagen**

## **Aufgabe 1) Einführung in Nebenläufigkeit**

Definition: Was ist Nebenläufigkeit? Unterschied zu Parallelität.

Nebenläufigkeit

- Es bedeutet, dass mehrere Aufgaben abwechselnd ausgeführt werden und so wirken als ob sie gleichzeitig laufen, auch wenn das nicht immer der Fall ist.

Parallelität

- Es bedeutet, dass Aufgaben wirklich gleichzeitig auf mehreren CPU Kernen ausgeführt werden.

Warum Nebenläufigkeit?

- Reaktive Anwendungen
    - Das Programm soll nicht einfrieren während es etwas im Hintergrund tut.
        - BSP: Mit Nebenläufigkeit läuft der Upload im Hintergrund und die App bleibt bedienbar.
- Performance‑Optimierung
    - Wartezeiten sinnvoll nutzen statt einfach zu warten.
        - BSP: Statt 2 Sekunden zu warten kann das Programm es in dieser Zeit schon andere Aufgaben erledigen.
- Nutzen moderner Mehrkernprozessoren
    - Moderne CPUs haben mehrere Kerne – ohne Nebenläufigkeit wird nur einer davon genutzt.
        - BSP: Ohne Nebenläufigkeit läuft ein Programm nur auf Kern 1  die anderen 7 liegen nutzlos einfach herum.

Typische Probleme:

- Race Conditions
    - Zwei Threads greifen gleichzeitig auf dieselbe Variable zu  wer zuletzt schreibt gewinnt, das Ergebnis ist falsch.
- Deadlocks
    - Zwei Threads warten gegenseitig aufeinander keiner kann weitermachen, alles blockiert.
- Livelocks
    - Wie ein Deadlock, aber beide Threads sind aktiv  sie reagieren aufeinander, kommen aber trotzdem nicht weiter.
- Sichtbarkeitsprobleme
    - Thread A schreibt einen neuen Wert, aber Thread B liest noch den alten Wert aus seinem CPU Cache.

## **Aufgabe 2.) The Basics of Java Concurrency**

```java
public class PDFTester {
    public static void main(String[] args) {
        Runnable runnable = new NewState();
        Thread t = new Thread(runnable);
        System.out.println(t.getState());
    }
}
class NewState implements Runnable {
    public void run() {
        System.out.println("Thread ist mashallah");
    }
}
```

![image.png](image.png)

```java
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
```

![image.png](image%201.png)

```java

public class BlockedState {
 public static void main(String[] args) throws
InterruptedException {
 Thread t1 = new Thread(new DemoBlockedRunnable());
 Thread t2 = new Thread(new DemoBlockedRunnable());

 t1.start();
 t2.start();

 Thread.sleep(1000);

 System.out.println(t2.getState());
 System.exit(0);
 }
}
class DemoBlockedRunnable implements Runnable {
 @Override
 public void run() {
 commonResource();
 }

 public static synchronized void commonResource() {
 while(true) {
 
 }
 }
}
```

![image.png](image%202.png)

```java
public class ingState implements Runnable {
 public static Thread t1;
 public static void main(String[] args) {
 t1 = new Thread(new ingState());
 t1.start();
 }
 public void run() {
 Thread t2 = new Thread(new DemoingStateRunnable());
 t2.start();
 try {
 t2.join();
 } catch (InterruptedException e) {
 Thread.currentThread().interrupt();
 e.printStackTrace();
 }
 }
}
class DemoingStateRunnable implements Runnable {
 public void run() {
 try {
 Thread.sleep(1000);
 } catch (InterruptedException e) {
 Thread.currentThread().interrupt();
 e.printStackTrace();
 }

 System.out.println(ingState.t1.getState());
 }
}
```

![image.png](image%203.png)

```java
public class TimedingState {
 public static void main(String[] args) throws InterruptedException {
 DemoTimeingRunnable runnable= new DemoTimeingRunnable();
 Thread t1 = new Thread(runnable);
 t1.start();

 Thread.sleep(1000);
 System.out.println(t1.getState());
 }
}
class DemoTimeingRunnable implements Runnable {
 @Override
 public void run() {
 try {
 Thread.sleep(5000);
 } catch (InterruptedException e) {
 Thread.currentThread().interrupt();
 e.printStackTrace();
 }
 }
}
```

![image.png](image%204.png)

```java
public class TerminatedState implements Runnable {
 public static void main(String[] args) throws
InterruptedException {
 Thread t1 = new Thread(new TerminatedState());
 t1.start();
 Thread.sleep(1000);
 System.out.println(t1.getState());
 }

 @Override
 public void run() {

 }
}
```

![image.png](image%205.png)

```java
public class NewThread extends Thread {
    public void run() {
        int i = 0;
        while (true) {
            System.out.println(this.getName() + ": New Thread is running..." + i++);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
```

SingleThreadExample

![image.png](image%206.png)

MultipleThreadsExample

```java
public class MultipleThreadsExample {
    public static void main(String[] args) {
        NewThread t1 = new NewThread();
        t1.setName("MyThread-1");
        NewThread t2 = new NewThread();
        t2.setName("MyThread-2");
        t1.start();
        t2.start();
    }
}
```

![image.png](image%207.png)

ExecutorExample

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        executor.submit(() -> {
            System.out.println("Task läuft in: " + Thread.currentThread().getName());
        });

        executor.shutdown();
    }
}
```

![image.png](image%208.png)

TimerExample

```java
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class TimerExample {
    public static void main(String[] args) {
        TimerTask task = new TimerTask() {
            public void run() {
                System.out.println("Task performed on: " + new Date() +
                        "\nThread's name: " + Thread.currentThread().getName());
            }
        };

        Timer timer = new Timer("Timer");
        long delay = 1000L;
        timer.schedule(task, delay);
    }
}
```

![image.png](image%209.png)

ScheduledExecutorExample

```java
import java.util.concurrent.*;

public class ScheduledExecutorExample {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(2);

     
        Callable<String> callableTask = () -> {
            System.out.println("Einmaliger Task: " + Thread.currentThread().getName());
            return "done";
        };
        executorService.schedule(callableTask, 1, TimeUnit.SECONDS);

        Runnable runnableTask = () -> {
            System.out.println("Wiederkehrender Task: " + Thread.currentThread().getName());
        };
        executorService.scheduleAtFixedRate(runnableTask, 100, 450, TimeUnit.MILLISECONDS);

        Thread.sleep(3000);
        executorService.shutdown();
    }
}
```

![image.png](image%2010.png)

Data.java

```java
public class Data {
 private String packet;

 private boolean transfer = true;
 public synchronized String receive() {
 while (transfer) {
 try {
 ();
 } catch (InterruptedException e) {
 Thread.currentThread().interrupt();
 System.err.println(“Thread Interrupted”);
 }
 }
 transfer = true;

 String returnPacket = packet;
 notifyAll();
 return returnPacket;
 }
 public synchronized void send(String packet) {
 while (!transfer) {
 try {
 ();
 } catch (InterruptedException e) {
 Thread.currentThread().interrupt();
 System.err.println(“Thread Interrupted”);
 }
 }
 transfer = false;

 this.packet = packet;
 notifyAll();
 }
}
```

DataExample.java

```java
public class DataExample {
    public static void main(String[] args) {
        Data data = new Data();

        Thread sender = new Thread(() -> {
            String[] packets = {"Paket 1", "Paket 2", "Paket 3", "Ende"};
            for (String packet : packets) {
                data.send(packet);
                System.out.println("Gesendet: " + packet);
            }
        });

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
```

![image.png](image%2011.png)

Sender

```java
import java.util.concurrent.ThreadLocalRandom;

public class Sender implements Runnable {
    private Data data;

    public Sender(Data data) {
        this.data = data;
    }

    public void run() {
        String[] packets = {
            "First packet",
            "Second packet",
            "Third packet",
            "Fourth packet",
            "End"
        };

        for (String packet : packets) {
            data.send(packet);
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 5000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Thread Interrupted");
            }
        }
    }
}
```

Receiver

```java
import java.util.concurrent.ThreadLocalRandom;

public class Receiver implements Runnable {
    private Data load;

    public Receiver(Data load) {
        this.load = load;
    }

    public void run() {
        for (String receivedMessage = load.receive();
             !"End".equals(receivedMessage);
             receivedMessage = load.receive()) {

            System.out.println(receivedMessage);
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 5000));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Thread Interrupted");
            }
        }
    }
}
```

NetworkExample

```java
public class NetworkExample {
    public static void main(String[] args) {
        Data data = new Data();
        Thread sender = new Thread(new Sender(data));
        Thread receiver = new Thread(new Receiver(data));

        sender.start();
        receiver.start();
    }
}
```

![image.png](image%2012.png)

## **Aufgabe 3.) Grundlagen**

### 3.1) Grundlagen: Threads in Java

ThreadBasics

```java
public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException {

        Thread zaehler = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Zähler-Thread: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        zaehler.start();

        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println("Buchstaben-Thread: " + c);
            Thread.sleep(500);
        }

        zaehler.join(); 
        System.out.println("Beide Threads fertig!");
    }
}
```

![image.png](image%2013.png)

Was macht der Code?

- Die Ausgabe wechselt sich meistens ab zwischen Zähler-Thread und Buchstaben-Thread, weil beide 500ms schlafen. Wer zuerst aufwacht darf zuerst ausgeben. Die genaue Reihenfolge ist aber nicht garantiert, das entscheidet das Betriebssystem. Am Ende wartet der Hauptthread mit join() bis der Zähler-Thread fertig ist

Erweiterung setPriority + yield

```java
public class ThreadBasicsErweiterung {
    public static void main(String[] args) throws InterruptedException {
        Thread zaehler = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Zähler-Thread: " + i);
                try {
                    Thread.sleep(500);
                    Thread.yield();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        zaehler.setPriority(Thread.MAX_PRIORITY);
        zaehler.start();

        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println("Buchstaben-Thread: " + c);
            Thread.sleep(500);
        }

        zaehler.join();
        System.out.println("Beide Threads fertig!");
    }
}
```

![image.png](image%2014.png)

Was meine Beobachtung hier ist:

- Auch mit MAX_PRIORITY und yield() ändert sich die Ausgabe kaum. Prioritäten in Java sind nur Hinweise an das Betriebssystem, es muss sich nicht daran halten. yield() sagt dem Thread er soll kurz pausieren, aber ob das wirklich passiert hängt vom System ab. Deshalb ist die Ausgabe nicht garantiert anders.

### 3.2) Gemeinsame Daten und Race Conditions

RaceCondition

```java
public class RaceCondition {
    static int count = 0;

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count++;
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count++;
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Endergebnis count = " + count);
        System.out.println("Erwartet wäre: 2000");
    }
}
```

![image.png](image%2015.png)

Warum ist das Ergebnis oft kleiner als 2000?

- count++ sieht aus wie eine Operation, ist aber eigentlich drei Schritte: Wert lesen, 1 dazuzählen, Wert zurückschreiben. Wenn beide Threads das gleichzeitig machen, können sie sich gegenseitig überschreiben. Thread 1 liest z.B. den Wert 5, Thread 2 liest auch 5, beide rechnen 6 und schreiben 6 zurück,  obwohl zweimal gezählt wurde steht trotzdem nur 6 drin. So gehen Increments verloren.

![image.png](07c12b7c-31b6-4e49-9a56-9356d7982aff.png)

## **Aufgabe 4.) Synchronisation**

### 4.1) Synchronisation mit synchronized

SynchronizedCounter

```java
public class SynchronizedCounter {
    static int count = 0;

    public static synchronized void increment() {
        count++;
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[4];

        for (int i = 0; i < 4; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    increment();
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Endergebnis: " + count);
        System.out.println("Erwartet:    4000");
    }
}
```

![image.png](image%2016.png)

Was macht der Code?

- 4 Threads erhöhen gleichzeitig einen gemeinsamen Zähler je 1000 mal. Durch synchronized auf der Methode darf immer nur ein Thread gleichzeitig rein. das Ergebnis ist immer genau 4000.

Erweiterung Performance-Vergleich

```java
// Variante 1: synchronized Methode
public static synchronized void incrementMethode() {
    count++;
}

// Variante 2: synchronized Block
public static void incrementBlock() {
    synchronized (SynchronizedCounter.class) {
        count++;
    }
}
```

Wieder geteilte Beobachtung:

- Beide Varianten liefern immer das richtige Ergebnis. Der Unterschied ist bei so einer einfachen Operation wie count++ kaum messbar. Der Block hat theoretisch einen kleinen Vorteil weil man damit nur genau das sperren kann was wirklich nötig ist

### 4.2) Warten und Signalisieren: wait / notify

PingPong

```java
public class PingPong {
    private static final Object lock = new Object();
    private static boolean pingDran = true;

    public static void main(String[] args) {
        int runden = 10;

        Thread ping = new Thread(() -> {
            for (int i = 0; i < runden; i++) {
                synchronized (lock) {
                    while (!pingDran) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.println("Ping");
                    pingDran = false;
                    lock.notifyAll();
                }
            }
        });

        Thread pong = new Thread(() -> {
            for (int i = 0; i < runden; i++) {
                synchronized (lock) {
                    while (pingDran) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.println("Pong");
                    pingDran = true;
                    lock.notifyAll();
                }
            }
        });

        ping.start();
        pong.start();
    }
}
```

![image.png](image%2017.png)

Was macht der Code?

- Zwei Threads wechseln sich ab – einer gibt "Ping" aus, einer "Pong". Mit wait() schläft ein Thread solange bis er dran ist, mit notifyAll() weckt er den anderen auf. Das läuft 10 Runden durch.

Erweiterung notify() statt notifyAll()

```java
pingDran = false;
lock.notify();
```

Was passiert mit notify() statt notifyAll()?

- Bei diesem Programm mit genau 2 Threads macht es keinen Unterschied, weil immer nur einer wartet. notify() weckt einen zufälligen wartenden Thread auf, notifyAll() weckt alle.

# **Teil B: Fortgeschrittene Anwendungen**

### **Aufgabe 5.) Höherstufige Synchronisationsmechanismen (java.util.concurrent)**

Theorie zu Lock/ReentrantLock, ReadWriteLock, Condition, Threadpools, Future, CompletableFuture:

Lock / ReentrantLock: Wie synchronized, aber flexibler – z.B. kann man mit tryLock() einen Timeout setzen statt ewig zu warten.

ReadWriteLock: Mehrere Threads dürfen gleichzeitig lesen, aber beim Schreiben muss jeder andere warten.

Condition: Ersetzt wait()/notify() beim ReentrantLock – Threads können warten (await()) und gezielt aufgeweckt werden (signal()).

Threadpools (Executor, ExecutorService, Executors): Statt immer neue Threads zu erstellen, werden fertige Threads wiederverwendet. Runnable hat keinen Rückgabewert, Callable<T> schon.

Future / CompletableFuture: Future ist ein Platzhalter für ein Ergebnis das noch berechnet wird – mit .get() wartet man darauf. CompletableFuture ist moderner und man kann Aktionen verketten ohne zu blockieren.

Was macht der Code?

- Erstellt einen Pool mit 3 Threads und schickt 10 Aufgaben rein. Jede Aufgabe wartet 1 Sekunde und gibt aus in welchem Thread sie läuft.

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            final int nr = i;
            executor.submit(() -> {
                System.out.println("Aufgabe " + nr + " läuft in: " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Aufgabe " + nr + " fertig.");
            });
        }

        executor.shutdown();
    }
}
```

![image.png](image%2018.png)

Was macht der Code?

- Macht dasselbe wie oben, aber jede Aufgabe berechnet zusätzlich eine Zufallszahl und gibt sie zurück. Am Ende werden alle 10 Zahlen addiert und die Summe ausgegeben.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.*;

public class CallableFutureExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> futures = new ArrayList<>();
        Random random = new Random();

        for (int i = 1; i <= 10; i++) {
            final int nr = i;
            futures.add(executor.submit(() -> {
                int zahl = random.nextInt(100);
                System.out.println("Aufgabe " + nr + ": " + zahl);
                Thread.sleep(1000);
                return zahl;
            }));
        }

        int summe = 0;
        for (Future<Integer> future : futures) {
            summe += future.get();
        }

        System.out.println("Summe: " + summe);
        executor.shutdown();
    }
}
```

![image.png](image%2019.png)

### **Aufgabe 6.) Thread-sichere Datenstrukturen und atomare Operationen**

Synchronisierte Collections vs. java.util.concurrent‑Collections (ConcurrentHashMap, CopyOnWriteArrayList etc.)

- Collections.synchronizedList() macht eine normale Liste thread-sicher, aber immer nur ein Thread darf gleichzeitig drauf zugreifen. ConcurrentHashMap oder CopyOnWriteArrayList sind schlauer – sie erlauben mehr gleichzeitige Zugriffe und sind dadurch schneller.

Atomare Variablen (AtomicInteger, AtomicReference) und lock‑freie Aktualisierung

- Statt synchronized zu verwenden kann man AtomicInteger nutzen  es macht Operationen wie count++ automatisch thread-sicher, ohne einen Lock zu brauchen. Das nennt sich lock-frei.

Ausprogrammierung von AtomicInteger

Was macht der Code? 

- 10 Threads erhöhen einen gemeinsamen AtomicInteger je 10.000 mal. Da AtomicInteger thread sicher ist, kommt am Ende immer genau 100.000 raus.

```java
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounter {
    static AtomicInteger count = new AtomicInteger(0);

    public static void main(String[] args) throws Exception {
        Thread[] threads = new Thread[10];

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10000; j++) {
                    count.incrementAndGet();
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Endergebnis: " + count.get());
        System.out.println("Erwartet: 100000");
    }
}
```

![image.png](image%2020.png)

Erweiterung ConcurrentHashMap

Was macht der Code?

- Jeder Thread speichert seinen eigenen Zählerstand in einer ConcurrentHashMap unter seinem Thread-Namen. Am Ende wird für jeden Thread ausgegeben wie oft er gezählt hat immer 10.000.

```java
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrentMapExample {
    static ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

    public static void main(String[] args) throws Exception {
        Thread[] threads = new Thread[10];

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                String name = Thread.currentThread().getName();
                for (int j = 0; j < 10000; j++) {
                    map.merge(name, 1, Integer::sum);
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        map.forEach((name, count) -> 
            System.out.println(name + " -> " + count));
    }
}
```

![image.png](image%2021.png)

### **Aufgabe 7.) Parallel Streams und Fork/Join**

parallelStream()

- Normale Streams verarbeiten Elemente nacheinander. parallelStream() teilt die Daten automatisch auf mehrere Threads auf und verarbeitet sie gleichzeitig. Gut für große Datenmengen wo die Reihenfolge egal ist.

Fork/Join Framework

- Eine große Aufgabe wird rekursiv in kleinere Teile zerlegt (Fork), diese werden parallel berechnet und am Ende wieder zusammengeführt (Join). Java nutzt dafür intern einen Work-Stealing-Pool – idle Threads klauen Aufgaben von anderen damit alle Kerne ausgelastet sind.

sequentiell vs. parallelStream ausprogrammiert

Was macht der Code? 

- Erstellt eine Liste mit 1 Million Zahlen und berechnet die Summe aller Quadrate einmal sequentiell und einmal parallel. Die Zeit wird jeweils gemessen und verglichen.

```java
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class ParallelStreamExample {
    public static void main(String[] args) {
        List<Long> zahlen = LongStream.range(0, 1_000_000)
                .boxed()
                .collect(Collectors.toList());

        long start1 = System.nanoTime();
        long summeSequentiell = zahlen.stream()
                .mapToLong(n -> n * n)
                .sum();
        long ende1 = System.nanoTime();

        long start2 = System.nanoTime();
        long summeParallel = zahlen.parallelStream()
                .mapToLong(n -> n * n)
                .sum();
        long ende2 = System.nanoTime();

        System.out.println("Summe sequentiell: " + summeSequentiell);
        System.out.println("Zeit sequentiell: " + (ende1 - start1) / 1_000_000 + " ms");
        System.out.println("Summe parallel: " + summeParallel);
        System.out.println("Zeit parallel: " + (ende2 - start2) / 1_000_000 + " ms");
    }
}
```

![image.png](image%2022.png)

Erweiterung: Fork/Join mit RecursiveTask

Was macht der Code?

- Die Liste wird rekursiv in zwei Hälften geteilt bis ein Teil kleiner als 10.000 Elemente ist. Dann wird die Summe der Quadrate direkt berechnet. Am Ende werden alle Teilergebnisse zusammenaddiert.

```java
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class ForkJoinExample {
    public static void main(String[] args) {
        List<Long> zahlen = LongStream.range(0, 1_000_000)
                .boxed()
                .collect(Collectors.toList());

        ForkJoinPool pool = new ForkJoinPool();
        long summe = pool.invoke(new QuadratSummeTask(zahlen, 0, zahlen.size()));
        System.out.println("Summe Fork/Join: " + summe);
    }
}

class QuadratSummeTask extends RecursiveTask<Long> {
    static final int SCHWELLENWERT = 10000;
    List<Long> zahlen;
    int von, bis;

    QuadratSummeTask(List<Long> zahlen, int von, int bis) {
        this.zahlen = zahlen;
        this.von = von;
        this.bis = bis;
    }

    @Override
    protected Long compute() {
        if (bis - von <= SCHWELLENWERT) {
            long summe = 0;
            for (int i = von; i < bis; i++) {
                summe += zahlen.get(i) * zahlen.get(i);
            }
            return summe;
        }

        int mitte = (von + bis) / 2;
        QuadratSummeTask links = new QuadratSummeTask(zahlen, von, mitte);
        QuadratSummeTask rechts = new QuadratSummeTask(zahlen, mitte, bis);
        links.fork();
        return rechts.compute() + links.join();
    }
}
```

![image.png](image%2023.png)

# **Teil C: Praktische Beispiele**

### **Aufgabe 8.) Praktische Beispiele - Producer Consumer**

Ohne wait()/notify()

- Producer produziert weiter obwohl der Buffer voll ist – Daten gehen verloren. Consumer liest obwohl nichts da ist – Programm crasht.

Ohne synchronized

- Race Condition – beide Threads greifen gleichzeitig auf den Buffer zu und überschreiben sich.

Ohne while beim wait()

- Ein Thread kann zufällig aufgeweckt werden obwohl die Bedingung noch nicht erfüllt ist – falsche Ergebnisse.

Erweiterung  Ringbuffer

Was macht der Code?

- Der Ringbuffer hat 5 Plätze. Der Producer schreibt Zahlen rein, der Consumer liest sie raus. Wenn der Buffer voll ist wartet der Producer, wenn er leer ist wartet der Consumer. writePos und readPos bewegen sich im Kreis durch das Array, daher der Name Ringbuffer.

```java
public class RingBuffer {
    private int[] buffer;
    private int size, count, readPos, writePos;

    RingBuffer(int size) {
        this.size = size;
        buffer = new int[size];
    }

    public synchronized void produce(int wert) throws InterruptedException {
        while (count == size) {
            wait();
        }
        buffer[writePos] = wert;
        writePos = (writePos + 1) % size;
        count++;
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (count == 0) {
            wait();
        }
        int wert = buffer[readPos];
        readPos = (readPos + 1) % size;
        count--;
        notifyAll();
        return wert;
    }
}

public class Producer implements Runnable {
    private RingBuffer buffer;

    Producer(RingBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                buffer.produce(i);
                System.out.println("Produziert: " + i);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class Consumer implements Runnable {
    private RingBuffer buffer;

    Consumer(RingBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                int wert = buffer.consume();
                System.out.println("Konsumiert: " + wert);
                Thread.sleep(800);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        RingBuffer buffer = new RingBuffer(5);
        new Thread(new Producer(buffer)).start();
        new Thread(new Consumer(buffer)).start();
    }
}
```

![image.png](image%2024.png)

## Aufgabe 9.) Praktische Beispiele - Hashing

Was macht der HashFinder?

- Das Programm sucht einen Nonce-Wert, der zusammen mit einem Basistext einen SHA-256-Hash ergibt, der mit einer bestimmten Anzahl von Nullen beginnt. Das ist im Prinzip das gleiche wie beim Bitcoin-Mining – nur viel kleiner.

HashFinder

```java
import java.security.MessageDigest;

public class HashFinder {

    public static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(input.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        String basis = "HTL";
        String ziel = "0000"; // Hash muss mit 4 Nullen beginnen
        int nonce = 0;

        long start = System.nanoTime();

        while (true) {
            String eingabe = basis + nonce;
            String hash = sha256(eingabe);
            if (hash.startsWith(ziel)) {
                long ende = System.nanoTime();
                System.out.println("Gefunden!");
                System.out.println("Eingabe: " + eingabe);
                System.out.println("Hash:    " + hash);
                System.out.println("Nonce:   " + nonce);
                System.out.println("Zeit:    " + (ende - start) / 1_000_000 + " ms");
                break;
            }
            nonce++;
        }
    }
}
```

![image.png](image%2025.png)

**Nonce variieren – Beobachtungen:**

Je mehr führende Nullen man verlangt, desto länger dauert die Suche:

- "0" → sehr schnell, fast sofort
- "000" → ein paar Millisekunden
- "0000" → deutlich länger, mehrere Sekunden möglich
- "00000" → kann Minuten dauern

Das liegt daran, dass jede extra Null die Wahrscheinlichkeit um Faktor 16 senkt (Hexadezimal).

**Praxisrelevante Erkenntnisse:**

Das ist genau das Prinzip hinter Proof-of-Work bei Kryptowährungen. Die Schwierigkeit wird über die Anzahl der Nullen geregelt. Mehr Nullen = mehr Rechenaufwand = mehr Sicherheit. Das erklärt auch warum Mining so viel Strom verbraucht.

ParallelHashFinder

Was macht der Code?

- Mehrere Threads suchen gleichzeitig nach dem passenden Nonce. Der Suchraum wird aufgeteilt – Thread 0 prüft 0, 4, 8 ..., Thread 1 prüft 1, 5, 9 ... usw. Wer zuerst findet, setzt ein Flag und alle anderen hören auf.

```java
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class ParallelHashFinder {

    static AtomicBoolean gefunden = new AtomicBoolean(false);
    static AtomicInteger ergebnis = new AtomicInteger(-1);

    public static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(input.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        String basis = "HTL";
        String ziel = "0000";
        int threadAnzahl = Runtime.getRuntime().availableProcessors();

        long start = System.nanoTime();

        Thread[] threads = new Thread[threadAnzahl];
        for (int t = 0; t < threadAnzahl; t++) {
            final int startNonce = t;
            threads[t] = new Thread(() -> {
                int nonce = startNonce;
                while (!gefunden.get()) {
                    try {
                        String hash = sha256(basis + nonce);
                        if (hash.startsWith(ziel) && !gefunden.getAndSet(true)) {
                            ergebnis.set(nonce);
                            System.out.println("Gefunden von: " + Thread.currentThread().getName());
                            System.out.println("Nonce: " + nonce);
                            System.out.println("Hash:  " + hash);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    nonce += threadAnzahl;
                }
            });
            threads[t].start();
        }

        for (Thread t : threads) t.join();

        long ende = System.nanoTime();
        System.out.println("Zeit parallel: " + (ende - start) / 1_000_000 + " ms");
        System.out.println("Threads genutzt: " + threadAnzahl);
    }
}
```

![image.png](image%2026.png)

Vergleich sequentiell vs. parallel:

- Der parallele HashFinder ist deutlich schneller, weil alle CPU-Kerne gleichzeitig arbeiten. Bei 4 Kernen ist er ca. 3-4x so schnell. Die Komplexität ist aber höher, weil man die Threads koordinieren muss und sicherstellen muss, dass nur einer das Ergebnis ausgibt.

## Aufgabe 10.) Objektorientierte und nebenläufige Rainbow‑Table‑Simulation

### Teil A: MiniRainbowTable

Was macht der Code?

- Die Klasse generiert alle möglichen Passwörter aus dem gegebenen Alphabet mit der angegebenen Länge und berechnet für jedes den SHA-256-Hash. Das läuft parallel über einen ExecutorService. Am Ende ist die ConcurrentHashMap mit Hash → Passwort befüllt.

```java
import java.security.MessageDigest;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MiniRainbowTable {

    private final ConcurrentHashMap<String, String> table = new ConcurrentHashMap<>();
    private final char[] alphabet;
    private final int laenge;

    public MiniRainbowTable(char[] alphabet, int laenge) throws Exception {
        this.alphabet = alphabet;
        this.laenge = laenge;
        aufbauen();
    }

    private void aufbauen() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(
            Runtime.getRuntime().availableProcessors()
        );
    
        generatePasswords("", executor);
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.MINUTES);
    }

    private void generatePasswords(String current, ExecutorService executor) {
        if (current.length() == laenge) {
            final String passwort = current;
            executor.submit(() -> {
                try {
                    String hash = sha256(passwort);
                    table.put(hash, passwort);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            return;
        }
        for (char c : alphabet) {
            generatePasswords(current + c, executor);
        }
    }

    public static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(input.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public ConcurrentHashMap<String, String> getRainbowTable() {
        return table;
    }
}
```

### Teil B: RainbowCracker

Was macht der Code?

- Die Klasse erstellt eine MiniRainbowTable, wählt ein zufälliges Passwort aus dem Suchraum, berechnet dessen Hash und sucht diesen dann in der Tabelle. Wenn alles korrekt ist, findet sie das Passwort immer.

```java
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class RainbowCracker {

    private final MiniRainbowTable rainbowTable;
    private final char[] alphabet;
    private final int laenge;

    public RainbowCracker(char[] alphabet, int laenge) throws Exception {
        this.alphabet = alphabet;
        this.laenge = laenge;
        System.out.println("Baue Rainbow Table auf...");
        long start = System.nanoTime();
        this.rainbowTable = new MiniRainbowTable(alphabet, laenge);
        long ende = System.nanoTime();
        System.out.println("Fertig in " + (ende - start) / 1_000_000 + " ms");
        System.out.println("Einträge: " + rainbowTable.getRainbowTable().size());
    }

    public void crack() throws Exception {
        String passwort = zufälligesPasswort();
        String hash = MiniRainbowTable.sha256(passwort);
        System.out.println("Gesuchtes Passwort (geheim): " + passwort);
        System.out.println("Hash:                        " + hash);

        ConcurrentHashMap<String, String> table = rainbowTable.getRainbowTable();
        String gefunden = table.get(hash);

        if (gefunden != null) {
            System.out.println("Passwort geknackt: " + gefunden);
        } else {
            System.out.println("Nicht gefunden.");
        }
    }

    private String zufälligesPasswort() {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < laenge; i++) {
            sb.append(alphabet[rnd.nextInt(alphabet.length)]);
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        char[] alphabet = "abc".toCharArray();
        int laenge = 3;

        System.out.println("Alphabet: " + new String(alphabet));
        System.out.println("Länge: " + laenge);
        System.out.println("Mögliche Passwörter: " + (int)Math.pow(alphabet.length, laenge));

        RainbowCracker cracker = new RainbowCracker(alphabet, laenge);
        cracker.crack();
    }
}
```

## Teil C: Zeitmessung und Analyse

![image.png](image%2027.png)

Auswirkungen von Alphabetgröße und Passwortlänge:

- Rechenzeit und Speicherbedarf wachsen exponentiell – je größer das Alphabet und je länger das Passwort, desto mehr Einträge gibt es. Bei Alphabet a-z und Länge 6 sind das schon 26^6 sind so circa 300 Millionen Einträge – da kommt man an den RAM-Limit. Bei Länge 3 mit kleinem Alphabet geht alles noch schnell.

### Teil D: Sicherheitseinordnung

Warum funktionieren Rainbow Tables nur ohne Salt?

- Ohne Salt ist der Hash eines Passworts immer gleich – sha256("abc") ergibt immer denselben Wert. Deswegen kann man eine Tabelle vorberechnen und dann einfach nachschlagen.

Warum macht ein Salt die Tabelle unbrauchbar?

Ein Salt ist eine zufällige Zeichenkette die vor dem Hashen an das Passwort angehängt wird. Für jedes Passwort in der Datenbank ist der Salt anders. Das bedeutet: selbst wenn zwei User dasselbe Passwort haben, sind ihre Hashes verschieden. Eine vorberechnete Rainbow Table bringt nichts mehr, weil man für jeden möglichen Salt eine eigene Tabelle bräuchte  das ist praktisch unmöglich.

## Aufgabe 11.) Objektorientierte und nebenläufige Bahnhofssimulation

### Teil A + B: Train und RailwayStation

Was macht der Code?

- Züge laufen als eigene Threads. Der Bahnhof verwaltet die Gleise über ein Semaphore-Array – jedes Gleis hat genau ein Semaphore mit einem Permit. Wenn ein Zug einfahren will, sucht er ein freies Gleis und macht acquire(). Beim Ausfahren gibt er es mit release() frei.

```java
import java.util.concurrent.Semaphore;

public class RailwayStation {

    private final int gleisAnzahl;
    private final Semaphore[] gleise;
    private final String[] belegung;

    public RailwayStation(int gleisAnzahl) {
        this.gleisAnzahl = gleisAnzahl;
        this.gleise = new Semaphore[gleisAnzahl];
        this.belegung = new String[gleisAnzahl];
        for (int i = 0; i < gleisAnzahl; i++) {
            gleise[i] = new Semaphore(1); 
            belegung[i] = "frei";
        }
    }

    public int einfahren(String zugName) throws InterruptedException {
        while (true) {
            for (int i = 0; i < gleisAnzahl; i++) {
                if (gleise[i].tryAcquire()) {
                    synchronized (belegung) {
                        belegung[i] = zugName;
                    }
                    return i;
                }
            }
            Thread.sleep(100);
        }
    }

    public void ausfahren(int gleisNr, String zugName) {
        synchronized (belegung) {
            belegung[gleisNr] = "frei";
        }
        gleise[gleisNr].release();
    }

    public synchronized String getBelegung() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < gleisAnzahl; i++) {
            sb.append("Gleis ").append(i + 1).append(": ").append(belegung[i]);
            if (i < gleisAnzahl - 1) sb.append(" | ");
        }
        sb.append("]");
        return sb.toString();
    }
}
```

```java
public class Train implements Runnable {

    private final int zugNr;
    private final int ankunftszeit;   
    private final int aufenthalt;    
    private final RailwayStation bahnhof;
    private final long simulationsStart;

    public Train(int zugNr, int ankunftszeit, int aufenthalt,
                 RailwayStation bahnhof, long simulationsStart) {
        this.zugNr = zugNr;
        this.ankunftszeit = ankunftszeit;
        this.aufenthalt = aufenthalt;
        this.bahnhof = bahnhof;
        this.simulationsStart = simulationsStart;
    }

    @Override
    public void run() {
        try {
            long wartezeit = ankunftszeit * 1000L -
                (System.currentTimeMillis() - simulationsStart);
            if (wartezeit > 0) Thread.sleep(wartezeit);

            long jetztSek = (System.currentTimeMillis() - simulationsStart) / 1000;
            System.out.println("[t=" + jetztSek + "s] Zug " + zugNr +
                " wartet auf freies Gleis...");

            int gleis = bahnhof.einfahren("Zug " + zugNr);

            jetztSek = (System.currentTimeMillis() - simulationsStart) / 1000;
            System.out.println("[t=" + jetztSek + "s] Zug " + zugNr +
                " EINGEFAHREN auf Gleis " + (gleis + 1) +
                " | " + bahnhof.getBelegung());

            Thread.sleep(aufenthalt * 1000L);

            bahnhof.ausfahren(gleis, "Zug " + zugNr);

            jetztSek = (System.currentTimeMillis() - simulationsStart) / 1000;
            System.out.println("[t=" + jetztSek + "s] Zug " + zugNr +
                " AUSGEFAHREN von Gleis " + (gleis + 1) +
                " | " + bahnhof.getBelegung());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```

```java
public class SimulationMain {
    public static void main(String[] args) throws InterruptedException {
        RailwayStation bahnhof = new RailwayStation(3); // 3 Gleise
        long start = System.currentTimeMillis();

        Thread[] züge = {
            new Thread(new Train(1, 0, 4, bahnhof, start)),
            new Thread(new Train(2, 1, 5, bahnhof, start)),
            new Thread(new Train(3, 2, 3, bahnhof, start)),
            new Thread(new Train(4, 2, 2, bahnhof, start)),
            new Thread(new Train(5, 3, 4, bahnhof, start)),
        };

        for (Thread t : züge) t.start();
        for (Thread t : züge) t.join();

        System.out.println("Alle Züge haben den Bahnhof verlassen.");
    }
}
```

![image.png](image%2028.png)

### Teil D: Analyse und Reflexion

Welche Probleme würden ohne Synchronisation auftreten?

- Ohne Semaphore könnten zwei Züge gleichzeitig das gleiche Gleis belegen das wäre eine Race Condition. Ohne blockierendes Warten würde ein Zug einfach auf ein volles Gleis fahren und alles crashen.

Gemeinsamkeiten mit Producer-Consumer:

- Es ist fast dasselbe Prinzip. Der Bahnhof ist der Buffer, die Züge sind Produzenten (die Platz wollen) und Konsumenten (die Platz freigeben). Die Gleise sind begrenzte Ressourcen  genau wie beim Buffer mit fixer Kapazität.

Warum Semaphore gut geeignet ist:

- Semaphore ist hier ideal weil man damit einfach sagen kann „maximal 1 Zug pro Gleis". Mit tryAcquire() kann man nicht-blockierend prüfen ob ein Gleis frei ist, ohne einen Deadlock zu riskieren. Wenn man synchronized + wait()/notify() nehmen würde, wäre der Code deutlich komplizierter.