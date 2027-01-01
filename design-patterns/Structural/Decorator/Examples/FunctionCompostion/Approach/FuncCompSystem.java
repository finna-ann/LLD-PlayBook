package Structural.Decorator.Examples.FunctionCompostion.Approach;

import java.util.function.Function;

public class FuncCompSystem {
    static void main(String[] args) {
        Function<Integer,Integer> square =x -> x*x;
        Function<Integer,Integer> incr = x -> x+1;

        System.out.println(square.apply(2));

        Function<Integer, Integer> x = square.andThen(incr);
        System.out.println(x.apply(3));
    }
}
