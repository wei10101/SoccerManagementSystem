package com.soccer.management.repository;

import com.soccer.management.model.DataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends DataModel> {
    private final Map<Long, T> dataMap = new HashMap<>();

    public void add(T item) {
        if (item == null || !item.validate()) return;
        dataMap.put(item.getId(), item);
    }

    public void addAll(List<T> items) {
        if (items == null) return;
        items.forEach(this::add);
    }

    public List<T> getAll() {
        return new ArrayList<>(dataMap.values());
    }

    public List<T> filter(Predicate<T> predicate) {
        return dataMap.values().stream().filter(predicate).collect(Collectors.toList());
    }

    public List<T> sort(Comparator<T> comparator) {
        return dataMap.values().stream().sorted(comparator).collect(Collectors.toList());
    }
}