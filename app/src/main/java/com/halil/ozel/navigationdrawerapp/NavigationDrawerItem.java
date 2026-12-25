package com.halil.ozel.navigationdrawerapp;

import java.util.List;

/** One row of the navigation drawer. */
public record NavigationDrawerItem(int title, int icon) {

    public static List<NavigationDrawerItem> getData() {
        return List.of(
                new NavigationDrawerItem(R.string.linux_commands, R.drawable.icon1),
                new NavigationDrawerItem(R.string.linux_file_system, R.drawable.icon2),
                new NavigationDrawerItem(R.string.linux_distributions, R.drawable.icon3),
                new NavigationDrawerItem(R.string.linux_vs_windows, R.drawable.icon4));
    }
}
