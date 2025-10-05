package package2;
import package1.Base;

public class OtherPackage {
    public void showAccess(){
        Base base = new Base();

        System.out.println(base.publicField);
        
        base.publicMethod();
    }
}
