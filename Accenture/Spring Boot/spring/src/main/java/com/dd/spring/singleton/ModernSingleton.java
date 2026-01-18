package com.dd.spring.singleton;

/***
 * This pattern is called Bill Pugh Singleton:

 * Uses static inner class for instance holding.

 * Combines lazy initialization and thread safety.

 * Recommended over synchronized or double-check locking versions.
 */
public class ModernSingleton {

    private ModernSingleton() {

    }

    private static class Holder {
        static final ModernSingleton INSTANCE = new ModernSingleton();
    }

    public static ModernSingleton getInstance() {
        return Holder.INSTANCE;
    }

}
