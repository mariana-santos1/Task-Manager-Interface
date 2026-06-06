package model;

import java.util.ArrayList;
import java.util.List;

public class TaskList<T> {

    private List<T> list = new ArrayList<>();

    public void insertElement(T element){
        list.add(element);
    }

    public void removeElement(T element){
        list.remove(element);
    }

    public List<T> getList(){
        return list;
    }
}