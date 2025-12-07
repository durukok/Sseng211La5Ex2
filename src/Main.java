public class Main{
    public static void main(String[] args){
        Student s1=new Student("Dua Lipa","Los Angeles");
        System.out.println(s1.toString());
        s1.setAddress("Vegas");
        System.out.println(s1.toString());
        System.out.println("Name:"+s1.getName()+" Address:"+s1.getAddress());
        s1.addCourseGrade("SENG211",70);
        s1.addCourseGrade("COME201",43);
        s1.addCourseGrade("COME205",88);
        s1.printGrades();
        System.out.println("The average grade is "+s1.getAverageGrade());

    }
}