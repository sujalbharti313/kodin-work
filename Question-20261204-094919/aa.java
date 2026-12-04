class student{
    String name;
    int roll_no;

    student(String n, int r){
        name = n;
        roll_no = r;
    }
    void show(){
        System.out.println(name+""+roll_no);
    }
}
class aa{
    public static void main(String args[]){
        student s1 = new student("Sujal",102);
        s1.show();

        student s2= new student("xyz",103);
        s2.show();
    }
}