package package1;

public class SamePackage {
    public void showAccess(){
        Base base = new Base();

        System.out.println(base.defaultField);
        System.out.println(base.protectedField);
        System.out.println(base.publicField);

        base.defaultMethod();
        base.protectedMethod();
        base.publicMethod();
    }
}
