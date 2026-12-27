// # Thread Sleep - sleep() Method
class Mythread extends Thread{
    @Override
    public void run(){
        for(int i = 1;i<6;i+=1){
            System.out.println(i);

            try{
                Thread.sleep(500);
            }catch(InterruptedException e){
                System.out.println(e);
            }
        }

    }
}
public class sleepMethod {
    public static void main(String[] args) {
    Mythread t1 = new Mythread();
    t1.start();
    }
    
}
