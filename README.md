# Navigation Drawer App

[![CI](https://github.com/halilozel1903/NavigationDrawerApp/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/NavigationDrawerApp/actions/workflows/ci.yml)

A navigation drawer in Java, built with `DrawerLayout`, a `Toolbar` and a `RecyclerView` inside a fragment. Each row opens its own screen.

| Home | Open drawer | Topic |
| :---: | :---: | :---: |
| <img src="docs/screenshots/home.png" width="220" alt="Home"> | <img src="docs/screenshots/drawer.png" width="220" alt="Open drawer"> | <img src="docs/screenshots/topic.png" width="220" alt="Topic"> |

## How it works

- `DrawerLayout` holds the screen and the drawer. The drawer is the child with `layout_gravity="start"`.
- `ActionBarDrawerToggle` connects the drawer to the toolbar and animates the menu icon.
- The rows live in a fragment with its own adapter, so the drawer can be reused on another screen.
- The back button closes an open drawer first. This uses `OnBackPressedCallback`, which also works with predictive back.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/NavigationDrawerApp.git
cd NavigationDrawerApp
./gradlew installDebug
```

The app needs Android 7.0 (API 24) or newer.
