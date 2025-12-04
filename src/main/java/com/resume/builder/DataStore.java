package com.resume.builder;

import java.util.*;
import java.util.function.Predicate;

/**
 * Generic DataStore class.
 */
public class DataStore<T> {
    private final List<T> items = new ArrayList<>();

    public void add(T item) { items.add(item); }
    public void remove(T item) { items.remove(item); }
    public List<T> getAll() { return new ArrayList<>(items); }

    public Optional<T> find(Predicate<T> predicate) {
        return items.stream().filter(predicate).findFirst();
    }

    public List<T> findAll(Predicate<T> predicate) {
        List<T> out = new ArrayList<>();
        items.stream().filter(predicate).forEach(out::add);
        return out;
    }

    // helper for forEach like usage
    public void findAll(Predicate<T> predicate, java.util.function.Consumer<T> consumer) {
        items.stream().filter(predicate).forEach(consumer);
    }
}
