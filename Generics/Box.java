package Generics;
// A generic class T is a place holder for a atype 
public class Box<T> {
    public T value;

    public Box(T value)
    {
        this.value= value;
    }

    public T get()
    {
        return value;
    }

    public void set(T newValue)
    {
        this.value=newValue;
    }

    public boolean isEmpty()
    {
        boolean empty = (value==null);
        return empty;
    }

    @Override
    public String toString()
    {
        String description = "Box [" +value+"]";
        return description;
    }
}
