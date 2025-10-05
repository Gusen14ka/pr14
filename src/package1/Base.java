package package1;

public class Base{
    String defaultField = "defaultField";
    private String privateField = "privateField";
    protected String protectedField = "protectedField";
    public String publicField = "publicField";

    void defaultMethod() {
        System.out.println("default (package-private) method");
    }

    private void privateMethod() {
        System.out.println("private method");
    }

    protected void protectedMethod() {
        System.out.println("protected method");
    }

    public void publicMethod() {
        System.out.println("public method");
    }


    public void showAccessInsideClass() {
        System.out.println("Внутри BaseClass:");
        privateMethod();
        defaultMethod();
        protectedMethod();
        publicMethod();
    }
}