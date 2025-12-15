package homework;

    public class InterfaceChild implements Interface1, Interface2, Interface3 {

        @Override
        public void method1() {
            System.out.println("Method 1 implemented in InterfaceChild class.");
        }

        @Override
        public void method2() {
            System.out.println("Method 2 implemented in InterfaceChild Class.");
        }

        @Override
        public void method3() {
            System.out.println("Method 3 implemented in InterfaceChild Class.");
        }
    }

