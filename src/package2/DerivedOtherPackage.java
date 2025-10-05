package package2;

import package1.Base;

public class DerivedOtherPackage extends Base {
    public void showAccess(){
        Base base = new Base();

        System.out.println(protectedField);
        System.out.println(base.publicField);

        protectedMethod();
        base.publicMethod();


    }
}
