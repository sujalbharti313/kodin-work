class student{
    String name;
    int roll_no;

    void show(){
        System.out.println(name+" "+roll_no);
    }
}
class untitled{
    public static void main (String args[]){
        student a1 = new student();
        a1.name = "Sujal Bharti";
        a1.roll_no = 102;
        a1.show();
        
        student a2 = new student();
        a2.name = "Beta";
        a2.roll_no = 103;
        a2.show();
    }
}