package Creational.Factory.Approach.StaticFactoryMethod;

class Test{
    int x;
    int y;
    int z;

    private Test(){};

    static Test MethodWithXandY(int x, int y){
        Test test = new Test();
        test.x = x;
        test.y = y;
        return test;
    }
    static Test MethodWithYandZ(int y, int z){
        Test test = new Test();
        test.y = y;
        test.z = z;
        return test;
    }
}

public class TestSystem {
    public static void main(String[] args) {

    }

}
