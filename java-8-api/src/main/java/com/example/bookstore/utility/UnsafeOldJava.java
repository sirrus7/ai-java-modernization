package com.example.bookstore.utility;

import sun.misc.Unsafe;
import java.lang.reflect.Field;
import java.security.ProtectionDomain;

public class UnsafeOldJava {
    @Override
    protected void finalize() throws Throwable { // Valid in Java 8, but problematic in Java 21
        System.out.println("Finalize method called");
        super.finalize();
    }

    public void UnsafeAccess() throws Exception {
        // Bypass encapsulation to access Unsafe
        Field theUnsafeField = Unsafe.class.getDeclaredField("theUnsafe");
        theUnsafeField.setAccessible(true);
        Unsafe unsafe = (Unsafe) theUnsafeField.get(null);

        byte[] bytecode = new byte[]{ /* Valid bytecode */ };
        
        // Define class dynamically using Unsafe
        Class<?> clazz = (Class<?>) Unsafe.class
            .getMethod("defineClass", String.class, byte[].class, int.class, int.class, ClassLoader.class, ProtectionDomain.class)
            .invoke(unsafe, "MyClass", bytecode, 0, bytecode.length, UnsafeOldJava.class.getClassLoader(), null);

        System.out.println("Defined class: " + clazz.getName());
    }
}
