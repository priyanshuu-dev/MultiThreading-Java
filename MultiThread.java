// # Thread Naming - getName() and setName()

class Mythread extends Thread{
   int start;
   int end ;

   Mythread(int start,int end){
    this.start = start;
    this.end = end;
   }

   public void run(){
    for(int i = start ; i<=end;i++){
        System.out.println(Thread.currentThread().getName() + " " +i);
    }
   }
}

public class MultiThread{
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());

        Mythread t1 = new Mythread(1,5);
        Mythread t2 = new Mythread(6, 10);

        t1.setName("firstThread");
        t2.setName("SecondThread");

        t1.start();
        t2.start();
    }
}
