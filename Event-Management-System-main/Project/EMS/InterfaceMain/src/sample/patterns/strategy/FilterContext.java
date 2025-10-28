package sample.patterns.strategy;

import javafx.collections.transformation.FilteredList;

public class FilterContext<T> {
    private FilterStrategy<T> strategy;

    public FilterContext(FilterStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FilterStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void applyFilter(FilteredList<T> filteredData, String searchText) {
        filteredData.setPredicate(item -> strategy.filter(item, searchText));
    }
} 