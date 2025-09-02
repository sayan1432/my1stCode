class Student{
    int rollno;
    String name;
    int marks;
}
public class objArr{
    public static void main(String a[]){
        Student s1 = new Student();
        s1.name ="A" ;
        s1.rollno= 23 ;
        s1.marks = 80 ;
        Student s2 = new Student();
        s2.name = "B";
        s2.rollno= 25;
        s2.marks = 65;
        Student s3 = new Student();
        s3.name = "C";
        s3.rollno= 21;
        s3.marks = 69;
        Student[] students = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        for (int i = 0; i < students.length; i++) {
            System.out.println("Put students roll no :-");
            // int students[i].rollno = Integer.parseInt(a[0]);
            System.out.println( " students Roll no : - " + students[i].rollno + " \n " + students[i].name + " : " + students[i].marks);
        }
    }
}