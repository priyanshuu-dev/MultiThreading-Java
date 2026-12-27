// # Thread Lifecycle - isAlive() Method

class Mythread extends Thread{
    @Override
    public void run(){
        System.out.println("Thread is alive");
    }
}

public class ThreadLifeCycle {
    public static void main(String[] args) {
        Mythread t1 = new Mythread();
        System.out.println(t1.isAlive());

        t1.start();

        System.out.println(t1.isAlive());
    }
}
