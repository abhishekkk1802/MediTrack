package com.airtribe.meditrack.util;

import java.util.Collection;
import java.util.HashMap;

public class DataStore<T> {
    private final HashMap<Integer,T> store = new HashMap<>();

    public void add(int id, T obj){
        store.put(id,obj);
    }

    public T get(int id){
        return store.get(id);
    }

    public Collection<T> getAll(){
        return store.values();
    }

    public void remove(int id){
        store.remove(id);
    }
}
