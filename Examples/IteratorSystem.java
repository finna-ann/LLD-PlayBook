package Behavioral.Iterators.Examples;

interface TestIterator<T> {
    boolean hasNext();
    T next();
}

class MyList implements TestIterator<Integer>{
    private int[] items;
    private int lastIndex;
    private int i;

    public boolean hasNext(){
        return i < lastIndex;
    }
    public Integer next(){
        if(hasNext()){
            i++;
            return items[i];
        }
        return null;
    }
}

public class IteratorSystem {
}
