package sample.patterns.strategy;

public interface FilterStrategy<T> {
    boolean filter(T item, String searchText);
} 