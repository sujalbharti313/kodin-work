class Task1 extends Thread{
    @Override
    public void run(){
        for(int i=1; i<=10; i++){
           System.out.println("Task 1:"+i);
           try{
            Thread.sleep(1000);
           }catch(InterruptedException e){
            e.printStackTrace();
           }
        }
    }
} 
class Task2 extends Thread{
    @Override
    public void run(){
        for (int i=1;i<=10;i++){
            System.out.println("Task 2:"+i);
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
public class aa{
    public static void main(String[] args){
        long start = System.currentTimeMillis();
        Task1 t1 = new Task1();

        Task2 t2 = new Task2();

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        long end= System.currentTimeMillis();

        System.out.println("Total time:"+(end-start)+"ms");
    }
}