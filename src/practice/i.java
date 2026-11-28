package practice;

interface e {
    void imp();
}

abstract class f{
    abstract void car();
}

class s implements e{
    public void imp(){
        System.out.println("hi");
    }
}
class Afrid extends f{
    public void car(){
        System.out.println("This is the sum");
    }
    public void carr(){
        System.out.println("This si the classsic");
    }
}
