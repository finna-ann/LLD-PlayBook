package Behavioral.Strategy.Examples;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

class Context{
    private Consumer<List<Integer>> sortStrategy;
    private BiFunction<List<Integer>,Integer,Integer> searchStrategy;

    public Context(Consumer<List<Integer>>sortStrategy, BiFunction<List<Integer>,Integer,Integer>searchStrategy){
        this.sortStrategy = sortStrategy;
        this.searchStrategy = searchStrategy;
    }

    public void setSortStrategy(Consumer<List<Integer>>sortStrategy){
        this.sortStrategy = sortStrategy;
    }

    public void setSearchStrategy(BiFunction<List<Integer>,Integer,Integer>searchStrategy){
        this.searchStrategy = searchStrategy;
    }

    public void sort(List<Integer> list){
        sortStrategy.accept(list);
    }

    public int search(List<Integer>list,int target){
        return searchStrategy.apply(list,target);
    }

}


public class LambdaStrategy {

    static void insertionSort(List<Integer>list){
        // TODO : Insertion Sort
    }

    static void quickSort(List<Integer>list){
        // TODO : Quick Sort
    }

    static void heapSort(List<Integer>list){
        // TODO : Heap Sort
    }

    static int linearSearch(List<Integer>list,int target){
        for (int i = 0; i< list.size(); i++){
            if(list.get(i) == target){
                return i;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 2, 12, 5, 4, 7));

        Context context = new Context(LambdaStrategy::insertionSort,LambdaStrategy::linearSearch);
        System.out.println(list);
        System.out.println(context.search(list,2));

        context.sort(list);
        System.out.println(list);
    }
}
