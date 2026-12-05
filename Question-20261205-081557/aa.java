class Race extends Thread{
    static int count = 0;
    @Override
    public void run(){
        for(int i = 0 ;i<1000;i++){
            count++;
        }
    }
}
class aa{
    public static void main(String[]args){
    Race t1 = new Race();
    Race t2 = new Race();

    t1.start();
    t2.start();

    try{
        t1.join();
        t2.join();
    }catch(Exception e){
        System.out.println(e);
    }
    System.out.println("Final Count:"+t2.count);
    }
}