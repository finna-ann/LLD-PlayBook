package Behavioral.Iterator.Approach;

interface TestIterator<T> {
    boolean hasNext();
    T next();
}

class MyIterator implements TestIterator<Integer>{
    private int[] items;
    private int lastIndex;
    private int i;

    public boolean hasNext(){
        return i < lastIndex;
    }
    public Integer next(){

        // can be used to perform some action before accessing next element

        if(hasNext()){
            i++;
            return items[i];
        }
        return null;
    }
}

public class IteratorSystem {
    public static void main(String[] args) {

    }
}
