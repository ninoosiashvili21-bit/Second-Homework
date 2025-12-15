package homework;

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        student1.name = "Nino";
        student1.age = 25;
        student1.courseName = "Automation";
        student1.printInfo();
        student1.printStudentInfo();

        Sound sound1 = new Sound();
        sound1.makeSound();

        int[] grades = {60, 70, 80, 90, 95, 100};
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] > 75) {
                System.out.println(grades[i]);
            }
        }
        Child child = new Child();

        child.public1 = "Public class";
        child.default1 = 10;
        child.setPrivate1(20);


        child.normalMethod();
        child.abstractMethod();

        System.out.println(child.public1);
        System.out.println(child.default1);
        System.out.println(child.getPrivate1());
        InterfaceChild child1 = new InterfaceChild();

        child1.method1();
        child1.method2();
        child1.method3();


        ArrayPrinter printer = new ArrayPrinter();

        int[] intArray = {10, 20, 30};
        String[] stringArray = {"First name", "Last name", "Gender"};

        printer.printArray(intArray);
        printer.printArray(stringArray);

    }


}




