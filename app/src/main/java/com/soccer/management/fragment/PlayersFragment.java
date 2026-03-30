package com.soccer.management.fragment;

import com.soccer.management.model.Player;
import java.util.List;

public class PlayersFragment extends BaseListFragment<Player> {
    @Override
    protected void loadData() {
        List<Player> list = provider.getPlayers();
        repo.addAll(list);
        dataList.addAll(list);
    }
}