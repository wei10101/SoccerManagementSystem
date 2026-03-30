package com.soccer.management;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.soccer.management.fragment.MatchesFragment;
import com.soccer.management.fragment.PlayersFragment;
import com.soccer.management.fragment.TeamsFragment;
import com.soccer.management.model.Team;
import com.soccer.management.model.Player;
import com.soccer.management.model.Match;
import java.util.Comparator;

public class MainActivity extends AppCompatActivity {
    private TabLayout tabLayout;
    private ViewPager2 vp;
    private SearchView sv;
    private TeamsFragment tf = new TeamsFragment();
    private PlayersFragment pf = new PlayersFragment();
    private MatchesFragment mf = new MatchesFragment();
    private boolean asc = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tabLayout = findViewById(R.id.tl_tabs);
        vp = findViewById(R.id.vp_pager);
        sv = findViewById(R.id.sv_search);

        vp.setAdapter(new FragmentStateAdapter(this) {
            @Override
            public int getItemCount() { return 3; }
            @Override
            public Fragment createFragment(int pos) {
                if (pos == 0) return tf;
                if (pos == 1) return pf;
                return mf;
            }
        });

        new TabLayoutMediator(tabLayout, vp, (t, p) -> {
            if (p == 0) t.setText("Teams");
            else if (p == 1) t.setText("Players");
            else t.setText("Matches");
        }).attach();

        sv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String q) { search(q); return true; }
            @Override
            public boolean onQueryTextChange(String q) { search(q); return true; }
        });

        findViewById(R.id.btn_sort).setOnClickListener(v -> {
            int pos = tabLayout.getSelectedTabPosition();
            if (pos == 0) {
                Comparator<Team> c = asc ? Comparator.comparing(Team::getName)
                        : Comparator.comparing(Team::getName).reversed();
                tf.sort(c);
            } else if (pos == 1) {
                Comparator<Player> c = asc ? Comparator.comparingInt(Player::getAge)
                        : Comparator.comparingInt(Player::getAge).reversed();
                pf.sort(c);
            } else {
                Comparator<Match> c = asc ? Comparator.comparing(Match::getDate)
                        : Comparator.comparing(Match::getDate).reversed();
                mf.sort(c);
            }
            asc = !asc;
        });
    }

    private void search(String q) {
        String s = q.toLowerCase().trim();
        int pos = tabLayout.getSelectedTabPosition();
        if (pos == 0) tf.filter(t -> t.getName().toLowerCase().contains(s));
        else if (pos == 1) pf.filter(p -> p.getName().toLowerCase().contains(s));
        else mf.filter(m -> m.getName().toLowerCase().contains(s));
    }
}