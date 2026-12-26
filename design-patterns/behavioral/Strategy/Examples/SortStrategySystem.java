package Behavioral.Strategy.Examples;

import java.util.ArrayList;
import java.util.List;

interface SortStrategy{
    void sort(List<Integer> list);
}

class InsertionSort implements SortStrategy{
    @Override
    public void sort(List<Integer> list){
        // TODO : InsertionSort Algorithm
    }
}
class QuickSort implements SortStrategy{
    @Override
    public void sort(List<Integer> list){
        // TODO : QuickSort Algorithm
    }
}
class HeapSort implements SortStrategy{
    @Override
    public void sort(List<Integer> list){
        // TODO : HeapSort Algorithm
    }
}

class SortingContext{
    SortStrategy strategy;
    public SortingContext(SortStrategy strategy){
        this.strategy = strategy;
    }

    public void applySort(List<Integer> input){
        strategy.sort(input);
    }
}


public class SortStrategySystem {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        SortingContext context = new SortingContext(new InsertionSort());
        context.applySort(list);
    }
}
