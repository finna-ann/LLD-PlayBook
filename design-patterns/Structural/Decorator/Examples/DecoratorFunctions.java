package Structural.Decorator.Examples;

import java.util.function.Function;
import java.util.stream.Stream;

public class DecoratorFunctions {
    static void main(String[] args) {
        Function<Integer,Integer> quadraticEq = composeQuadraticEq();

        int result = quadraticEq.apply(2);
        System.out.println(result);
    }

    private static Function<Integer,Integer> composeQuadraticEq(){
        return Stream.of(
                square(),
                multiplyByFactor(4),
                incrByFactor(multiplyByFactor(3).apply(2)),
                incrByFactor(3)
        ).reduce(Function.identity(), Function::andThen);
    }

    private static Function<Integer,Integer> square(){return x -> x*x; }
    private static Function<Integer,Integer> incrByFactor(int factor){return x -> x+factor;}
    private static Function<Integer,Integer> multiplyByFactor(int factor){return x -> x*factor;}

}
