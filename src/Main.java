import package1.*;
import package2.*;

public class Main {
    public static void main(String[] args){
        System.out.println("=== Доступ внутри класса ===");
        Base base = new Base();
        base.showAccessInsideClass();

        System.out.println("\n=== Доступ из того же пакета ===");
        SamePackage same = new SamePackage();
        same.showAccess();

        System.out.println("\n=== Доступ из другого пакета через наследника ===");
        DerivedOtherPackage derived = new DerivedOtherPackage();
        derived.showAccess();

        System.out.println("\n=== Доступ из другого пакета без наследования ===");
        OtherPackage other = new OtherPackage();
        other.showAccess();

    }
}