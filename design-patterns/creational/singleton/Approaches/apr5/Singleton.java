package Creational.Singleton.Approaches.apr5;

// static inner class approach -- initialized lazily and thread safe by default

// follow up -- which one of these approaches is best ?
//      -- in regards to that, we don't really have to do any of it as enum classes in java are by default singleton

public class Singleton {
    private Singleton() {};

    private static class SingletonHolder {
        private static final Singleton singleton = new Singleton() ;
    }
    public static Singleton getInstance() {
        return SingletonHolder.singleton;
    }
}
