package com.soccer.management.fragment;

import com.soccer.management.model.Team;
import java.util.List;

public class TeamsFragment extends BaseListFragment<Team> {
    @Override
    protected void loadData() {
        List<Team> list = provider.getTeams();
        repo.addAll(list);
        dataList.addAll(list);
    }
}