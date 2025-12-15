package homework;

class Child extends Parent {
    public String public1;
    int default1;
    private int private1;

    @Override
    void abstractMethod() {
        System.out.println("აბსტრაქტული მეთოდი შვილ კლასში");
    }

    public void setPrivate1(int value) {
        this.private1 = value;
    }

    public int getPrivate1() {
        return private1;
    }
}