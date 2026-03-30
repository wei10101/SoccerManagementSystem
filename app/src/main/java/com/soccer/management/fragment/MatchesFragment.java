package com.soccer.management.fragment;

import com.soccer.management.model.Match;
import java.util.List;

public class MatchesFragment extends BaseListFragment<Match> {
    @Override
    protected void loadData() {
        List<Match> list = provider.getMatches();
        repo.addAll(list);
        dataList.addAll(list);
    }
}