package com.soccer.management.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.soccer.management.R;
import com.soccer.management.model.DataModel;
import com.soccer.management.repository.Repository;
import com.soccer.management.util.DataProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public abstract class BaseListFragment<T extends DataModel> extends Fragment {
    protected Repository<T> repo = new Repository<>();
    protected DataProvider provider = new DataProvider();
    protected ListView listView;
    protected ArrayAdapter<T> adapter;
    protected List<T> dataList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_list, container, false);
        listView = v.findViewById(R.id.lv_data);
        loadData();
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, dataList);
        listView.setAdapter(adapter);
        return v;
    }

    protected abstract void loadData();

    public void filter(Predicate<T> p) {
        List<T> res = repo.filter(p);
        dataList.clear();
        dataList.addAll(res);
        adapter.notifyDataSetChanged();
    }

    public void sort(Comparator<T> c) {
        List<T> res = repo.sort(c);
        dataList.clear();
        dataList.addAll(res);
        adapter.notifyDataSetChanged();
    }
}